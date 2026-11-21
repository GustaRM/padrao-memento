package padroescomportamentais.memento;

/** Originator: cria mementos do próprio estado e se restaura a partir deles. */
public class Peticao {

    private String titulo;
    private String texto = "";
    private StatusPeticao status = StatusPeticao.RASCUNHO;

    public Peticao(String titulo) {
        this.titulo = titulo;
    }

    public void setTitulo(String titulo) {
        verificarEditavel();
        this.titulo = titulo;
    }

    public void escrever(String trecho) {
        verificarEditavel();
        texto = texto.isEmpty() ? trecho : texto + "\n" + trecho;
    }

    public void enviarParaRevisao() {
        verificarEditavel();
        status = StatusPeticao.EM_REVISAO;
    }

    public void protocolar() {
        if (status != StatusPeticao.EM_REVISAO) {
            throw new IllegalStateException("Só é possível protocolar petição em revisão");
        }
        status = StatusPeticao.PROTOCOLADA;
    }

    public PeticaoMemento salvar(String rotulo) {
        return new PeticaoMemento(titulo, texto, status, rotulo);
    }

    public void restaurar(PeticaoMemento memento) {
        verificarEditavel();
        this.titulo = memento.getTitulo();
        this.texto = memento.getTexto();
        this.status = memento.getStatus();
    }

    private void verificarEditavel() {
        if (status == StatusPeticao.PROTOCOLADA) {
            throw new IllegalStateException("Petição protocolada não pode ser alterada");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTexto() {
        return texto;
    }

    public StatusPeticao getStatus() {
        return status;
    }
}
