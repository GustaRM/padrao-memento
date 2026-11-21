package padroescomportamentais.memento;

import java.util.ArrayList;
import java.util.List;

/** Caretaker: guarda os mementos, sem conhecer nem alterar o conteúdo deles. */
public class HistoricoVersoes {

    private final List<PeticaoMemento> versoes = new ArrayList<>();

    public void salvar(Peticao peticao, String rotulo) {
        versoes.add(peticao.salvar(rotulo));
    }

    public void restaurarVersao(Peticao peticao, int indice) {
        if (indice < 0 || indice >= versoes.size()) {
            throw new IllegalArgumentException("Índice de versão inválido: " + indice);
        }
        peticao.restaurar(versoes.get(indice));
    }

    public void desfazer(Peticao peticao) {
        if (versoes.isEmpty()) {
            throw new IllegalStateException("Não há versões salvas");
        }
        peticao.restaurar(versoes.get(versoes.size() - 1));
        versoes.remove(versoes.size() - 1);
    }

    public List<String> getRotulos() {
        List<String> rotulos = new ArrayList<>();
        for (PeticaoMemento m : versoes) {
            rotulos.add(m.getRotulo());
        }
        return rotulos;
    }

    public int quantidade() {
        return versoes.size();
    }
}
