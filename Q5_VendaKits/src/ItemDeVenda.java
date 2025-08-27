public class ItemDeVenda {
    private ComponenteDVenda componente;
    private int quantidade;

    public ItemDeVenda(ComponenteDVenda componente, int quantidade) {
        this.componente = componente;
        this.quantidade = quantidade;
    }

    public ComponenteDVenda getComponente() {
        return componente;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public double getSubTotal() {
        return componente.getPreco() * quantidade;
    }

    @Override
    public String toString() {
        return String.format("%s %d x %.2f = %.2f%n", componente.getNome(), quantidade, componente.getPreco(), getSubTotal());
    }
}