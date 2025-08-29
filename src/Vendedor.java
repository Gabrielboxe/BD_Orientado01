public class Vendedor implements IUsuario {
    private int idVendedor;
    private String nome;

    public Vendedor(int idVendedor, String nome) {
        this.idVendedor = idVendedor;
        this.nome = nome;
    }

    @Override
    public String getNome() {
        return nome;
    }

    public int getIdVendedor() { return idVendedor; }
}