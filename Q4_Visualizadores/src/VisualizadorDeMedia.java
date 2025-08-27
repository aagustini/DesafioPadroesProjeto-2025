import java.util.List;

public class VisualizadorDeMedia implements Observer {
    private FonteDeDados fonteDeDados;

    public VisualizadorDeMedia(FonteDeDados fonteDeDados) {
        this.fonteDeDados = fonteDeDados;
        this.fonteDeDados.adicionarObservador(this); // Adiciona a si mesmo como observador
    }

    @Override
    public void atualizar() {
        exibeMedia();
    }

    public void exibeMedia() {
        List<Integer> valores = fonteDeDados.getValores();
        double media = valores.stream()
            .mapToInt(Integer::intValue)
            .average()
            .orElse(0.0);
        System.out.println("Media: " + media + ", quantidade de elementos analisados: " + valores.size());
    }
}