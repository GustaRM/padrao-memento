package padroescomportamentais.memento;

/**
 * Memento: fotografia imutável do estado da petição.
 * Os dados só são lidos pela própria Peticao (getters package-private);
 * o caretaker enxerga apenas o rótulo.
 */
public final class PeticaoMemento {

    private final String titulo;
    private final String texto;
    private final StatusPeticao status;
    private final String rotulo;

    PeticaoMemento(String titulo, String texto, StatusPeticao status, String rotulo) {
        this.titulo = titulo;
        this.texto = texto;
        this.status = status;
        this.rotulo = rotulo;
    }

    String getTitulo() {
        return titulo;
    }

    String getTexto() {
        return texto;
    }

    StatusPeticao getStatus() {
        return status;
    }

    public String getRotulo() {
        return rotulo;
    }
}
