package padroescomportamentais.memento;

public class Main {

    public static void main(String[] args) {
        Peticao peticao = new Peticao("Ação de Indenização por Danos Morais");
        HistoricoVersoes historico = new HistoricoVersoes();

        peticao.escrever("DOS FATOS: o autor teve seu nome negativado indevidamente.");
        historico.salvar(peticao, "v1 - fatos");

        peticao.escrever("DO PEDIDO: indenização de R$ 50.000,00.");
        historico.salvar(peticao, "v2 - pedido");

        peticao.escrever("Trecho redigido por engano.");
        System.out.println("Antes de desfazer:\n" + peticao.getTexto());

        historico.desfazer(peticao);
        System.out.println("\nDepois de desfazer:\n" + peticao.getTexto());
        System.out.println("\nVersões salvas: " + historico.getRotulos());
    }
}
