package padroescomportamentais.memento;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PeticaoTest {

    private static final String FATOS = "DOS FATOS: o autor teve seu nome negativado indevidamente.";
    private static final String PEDIDO = "DO PEDIDO: indenização de R$ 50.000,00.";

    private Peticao peticao;
    private HistoricoVersoes historico;

    @BeforeEach
    void iniciar() {
        peticao = new Peticao("Ação de Indenização");
        historico = new HistoricoVersoes();
    }

    @Test
    void peticaoDeveComecarComoRascunhoVazio() {
        assertEquals("", peticao.getTexto());
        assertEquals(StatusPeticao.RASCUNHO, peticao.getStatus());
    }

    @Test
    void deveRestaurarVersaoAnterior() {
        peticao.escrever(FATOS);
        historico.salvar(peticao, "v1");
        peticao.escrever(PEDIDO);
        historico.restaurarVersao(peticao, 0);
        assertEquals(FATOS, peticao.getTexto());
    }

    @Test
    void deveRestaurarTituloEStatus() {
        historico.salvar(peticao, "v1");
        peticao.setTitulo("Outro título");
        peticao.enviarParaRevisao();
        historico.restaurarVersao(peticao, 0);
        assertEquals("Ação de Indenização", peticao.getTitulo());
        assertEquals(StatusPeticao.RASCUNHO, peticao.getStatus());
    }

    @Test
    void deveRestaurarQualquerVersaoDoHistorico() {
        peticao.escrever(FATOS);
        historico.salvar(peticao, "v1");
        peticao.escrever(PEDIDO);
        historico.salvar(peticao, "v2");
        peticao.escrever("Trecho final");

        historico.restaurarVersao(peticao, 1);
        assertEquals(FATOS + "\n" + PEDIDO, peticao.getTexto());
        historico.restaurarVersao(peticao, 0);
        assertEquals(FATOS, peticao.getTexto());
        assertEquals(2, historico.quantidade());
    }

    @Test
    void desfazerDeveVoltarParaUltimaVersaoERemovela() {
        peticao.escrever(FATOS);
        historico.salvar(peticao, "v1");
        peticao.escrever(PEDIDO);
        historico.salvar(peticao, "v2");
        peticao.escrever("Trecho por engano");

        historico.desfazer(peticao);
        assertEquals(FATOS + "\n" + PEDIDO, peticao.getTexto());
        historico.desfazer(peticao);
        assertEquals(FATOS, peticao.getTexto());
        assertEquals(0, historico.quantidade());
    }

    @Test
    void naoDeveDesfazerSemVersoes() {
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> historico.desfazer(peticao));
        assertEquals("Não há versões salvas", e.getMessage());
    }

    @Test
    void deveRejeitarIndiceInvalido() {
        historico.salvar(peticao, "v1");
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class,
                () -> historico.restaurarVersao(peticao, 5));
        assertEquals("Índice de versão inválido: 5", e.getMessage());
        assertThrows(IllegalArgumentException.class, () -> historico.restaurarVersao(peticao, -1));
    }

    @Test
    void mementoNaoDeveMudarQuandoPeticaoMuda() {
        peticao.escrever(FATOS);
        historico.salvar(peticao, "v1");
        peticao.escrever(PEDIDO);
        peticao.setTitulo("Novo título");
        historico.restaurarVersao(peticao, 0);
        assertEquals(FATOS, peticao.getTexto());
        assertEquals("Ação de Indenização", peticao.getTitulo());
    }

    @Test
    void deveListarRotulosDasVersoes() {
        historico.salvar(peticao, "v1 - fatos");
        historico.salvar(peticao, "v2 - pedido");
        assertEquals(2, historico.getRotulos().size());
        assertEquals("v1 - fatos", historico.getRotulos().get(0));
        assertEquals("v2 - pedido", historico.getRotulos().get(1));
    }

    @Test
    void peticaoProtocoladaNaoPodeSerAlteradaNemRestaurada() {
        historico.salvar(peticao, "v1");
        peticao.enviarParaRevisao();
        peticao.protocolar();
        assertEquals(StatusPeticao.PROTOCOLADA, peticao.getStatus());
        IllegalStateException e = assertThrows(IllegalStateException.class, () -> peticao.escrever("x"));
        assertEquals("Petição protocolada não pode ser alterada", e.getMessage());
        assertThrows(IllegalStateException.class, () -> historico.restaurarVersao(peticao, 0));
    }

    @Test
    void soPodeProtocolarPeticaoEmRevisao() {
        IllegalStateException e = assertThrows(IllegalStateException.class, peticao::protocolar);
        assertEquals("Só é possível protocolar petição em revisão", e.getMessage());
    }
}
