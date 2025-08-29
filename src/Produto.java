public class Produto {
    private String nome;
    private String descricao;
    private double valorUnitario;
    private int quantidadeEmEstoque;
    private Categoria categoria;
    private SubCategoria subcategoria;
    private Fabricante fabricante;

    public Produto(String nome, String descricao, double valorUnitario, int quantidadeEmEstoque, Categoria categoria, SubCategoria subcategoria, Fabricante fabricante) {
        this.nome = nome;
        this.descricao = descricao;
        this.valorUnitario = valorUnitario;
        this.quantidadeEmEstoque = quantidadeEmEstoque;
        this.categoria = categoria;
        this.subcategoria = subcategoria;
        this.fabricante = fabricante;
    }

    public String getNome() { return nome; }

    public double getValorUnitario() {
        return valorUnitario;
    }
}