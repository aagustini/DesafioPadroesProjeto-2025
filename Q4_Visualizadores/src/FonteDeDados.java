import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class FonteDeDados {
    private List<Integer> lst;
    private List<Observer> observadores; // Lista de observadores

    public FonteDeDados() {
        lst = new LinkedList<>();
        observadores = new ArrayList<>();
    }

    public void add(Integer value) {
        if (value < 0) throw new IllegalArgumentException("Valor invalido");
        lst.add(value);
        notificarObservadores(); // Notifica todos os observadores
    }

    public int quantidade() {
        return lst.size();
    }

    public List<Integer> getValores() {
        return new ArrayList<>(lst);
    }

    // Métodos para gerenciar observadores
    public void adicionarObservador(Observer observer) {
        observadores.add(observer);
    }

    public void removerObservador(Observer observer) {
        observadores.remove(observer);
    }

    // Método para notificar todos os observadores
    private void notificarObservadores() {
        for (Observer observer : observadores) {
            observer.atualizar();
        }
    }
}