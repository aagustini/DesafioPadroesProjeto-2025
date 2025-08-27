import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FonteDeDados {
    private List<Integer> FonteDados;
    private List<Observer> Observadores; // Lista de observadores

    public FonteDeDados() {
        FonteDados = new LinkedList<>();
        Observadores = new ArrayList<>();
    }

    public void add(Integer value) {
        if (value < 0) throw new IllegalArgumentException("Valor invalido");
        FonteDados.add(value);
        notificarObservadores(); 
    }

    public int quantidade() {
        return FonteDados.size();
    }

    public List<Integer> getValores() {
        return new ArrayList<>(FonteDados);
    }

    // Métodos para gerenciar observadores
    public void adicionarObservador(Observer observer) {
        Observadores.add(observer);
    }

    public void removerObservador(Observer observer) {
        Observadores.remove(observer);
    }

    // Método para notificar todos os observadores
    private void notificarObservadores() {
        for (Observer observer : Observadores) {
            observer.atualizar();
        }
    }
}