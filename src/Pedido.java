import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Pedido {
    private Date dataPedido;
    private String status;
    private double valorTotal;
    private boolean aprovadoSupervisor;
    private Cliente cliente;
    private Vendedor vendedor;
    private FormaPagamento formaPagamento;
    private List<ItemPedido> itens = new ArrayList<>();

    public Pedido(Cliente cliente, Vendedor vendedor, FormaPagamento formaPagamento) {
        this.dataPedido = new Date();
        this.status = "Em Processamento";
        this.aprovadoSupervisor = false;
        this.cliente = cliente;
        this.vendedor = vendedor;
        this.formaPagamento = formaPagamento;
        this.valorTotal = 0.0;
    }

    public void adicionarItem(ItemPedido item) {
        this.itens.add(item);
        this.valorTotal += item.getValorTotal();
    }

    public void aprovar(Supervisor supervisor) {
        this.aprovadoSupervisor = true;
        this.status = "Aprovado pelo Supervisor " + supervisor.getNome();
    }

    public double getValorTotal() { return valorTotal; }
}