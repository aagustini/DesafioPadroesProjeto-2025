import java.util.List;

public class VisualizadorDeSomatorio implements Observer {
    private FonteDeDados fonteDeDados;

    public VisualizadorDeSomatorio(FonteDeDados fonteDeDados) {
        this.fonteDeDados = fonteDeDados;
        this.fonteDeDados.adicionarObservador(this); // Adiciona a si mesmo como observador
    }

    @Override
    public void atualizar() {
        exibeSomatorio();
    }

    public void exibeSomatorio() {
        List<Integer> valores = fonteDeDados.getValores();
        Integer soma = valores.stream()
            .mapToInt(Integer::intValue)
            .sum();
        System.out.println("Somatorio: " + soma + ", quantidade de elementos analisados: " + valores.size());
    }
}