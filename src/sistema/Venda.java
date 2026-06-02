package sistema;

public class Venda {
    private Cliente cliente;
    private Automovel automovel;
    private int qtde;
    private double preco;

    public Venda(Cliente cliente, Automovel automovel, int qtde, double preco) {
        this.cliente = cliente;
        this.automovel = automovel;
        this.qtde = qtde;
        this.preco = preco;
    }

    public double calcularTotal() {
        return this.qtde * this.preco;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Automovel getAutomovel() {
        return automovel;
    }

    public void setAutomovel(Automovel automovel) {
        this.automovel = automovel;
    }

    public int getQtde() {
        return qtde;
    }

    public void setQtde(int qtde) {
        this.qtde = qtde;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}