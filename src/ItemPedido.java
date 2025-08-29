public class ItemPedido {
    private Produto produto;
    private int quantidade;
    private double valorUnitario;
    private double valorTotal;

    public ItemPedido(Produto produto, int quantidade) {
        this.produto = produto;
        this.quantidade = quantidade;
        this.valorUnitario = produto.getValorUnitario();
        this.valorTotal = this.valorUnitario * quantidade;
    }


    public Produto getProduto() { return produto; }
    public int getQuantidade() { return quantidade; }
    public double getValorUnitario() { return valorUnitario; }
    public double getValorTotal() { return valorTotal; }
}