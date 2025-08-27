import java.util.ArrayList;
import java.util.List;

public class KitProdutos implements ComponenteDVenda {
    private int id;
    private String nome;
    private List<ComponenteDVenda> componentes;

    public KitProdutos(int id, String nome) {
        this.id = id;
        this.nome = nome;
        this.componentes = new ArrayList<>();
    }

    public void adicionarComponente(ComponenteDVenda componente) {
        componentes.add(componente);
    }

    @Override
    public String getNome() {
        return nome;
    }

    @Override
    public double getPreco() {
        double precoTotal = 0.0;
        for (ComponenteDVenda componente : componentes) {
            precoTotal += componente.getPreco();
        }
        return precoTotal;
    }

    public int getId() {
        return id;
    }
}