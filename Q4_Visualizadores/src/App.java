import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        var dados = new FonteDeDados();

        // Apenas cria os visualizadores, que se registram automaticamente
        var cm = new VisualizadorDeMedia(dados);
        var cs = new VisualizadorDeSomatorio(dados);

        Scanner s = new Scanner(System.in);
        int valor = 0;
        while (true) {
            System.out.println("\nEntre um valor positivo maior que zero (? > 0):");
            try {
                valor = Integer.parseInt(s.nextLine());
                if (valor == 0) {
                    break;
                }
                dados.add(valor); // Apenas adiciona o valor; a notificação ocorre "automaticamente"
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
            }
        }
        System.out.println("Fim");
        s.close();
    }
}