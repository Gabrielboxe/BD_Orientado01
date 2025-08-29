public class Supervisor implements IUsuario {
    private int idSupervisor;
    private String nome;

    public Supervisor(int idSupervisor, String nome) {
        this.idSupervisor = idSupervisor;
        this.nome = nome;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public int getIdSupervisor() { return idSupervisor; }
}