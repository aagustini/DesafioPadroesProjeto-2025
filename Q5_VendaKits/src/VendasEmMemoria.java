import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class VendasEmMemoria implements VendasFachada {
    private List<ComponenteDVenda> componentes;

    public VendasEmMemoria() {
        componentes = new ArrayList<>();
        
        // Produtos individuais
        Produto caneta = new Produto(1, "Caneta", 1.55);
        Produto borracha = new Produto(2, "Borracha", 1.15);
        Produto caderno = new Produto(3, "Caderno", 32.99);

        // Kit de produtos
        KitProdutos kitEscolar = new KitProdutos(4, "Kit Escolar");
        kitEscolar.adicionarComponente(caneta);
        kitEscolar.adicionarComponente(borracha);
        kitEscolar.adicionarComponente(caderno);

        componentes.add(caneta);
        componentes.add(borracha);
        componentes.add(caderno);
        componentes.add(kitEscolar);
    }

    @Override
    public Venda iniciarVenda() {
        return new Venda(LocalDateTime.now());
    }

    @Override
    public void registrarVenda(Venda umaVenda, int codigoProduto, int quantidade) {
        ComponenteDVenda componente = componentes.stream()
                .filter(c -> c instanceof Produto && ((Produto) c).getId() == codigoProduto || c instanceof KitProdutos && ((KitProdutos) c).getId() == codigoProduto)
                .findFirst()
                .orElse(null);

        if (componente != null) {
            umaVenda.registrarVenda(componente, quantidade);
        }
    }

    @Override
    public String emitirComprovante(Venda umaVenda) {
        return umaVenda.emitirComprovante();
    }

    @Override
    public List<ComponenteDVenda> buscarProdutos() {
        return Collections.unmodifiableList(componentes);
    }
}