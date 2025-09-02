import java.util.ArrayList;
import java.util.Date;
import java.util.Calendar;

public class CentralDeInformacoes {
    private ArrayList<Passageiro> todosOsPassageiros;
    private ArrayList<Corrida> todasAsCorridas;

    public CentralDeInformacoes() {
        this.todosOsPassageiros = new ArrayList<>();
        this.todasAsCorridas = new ArrayList<>();
    }

    public boolean adicionarCorrida(Corrida corrida) {
        if (recuperarCorridaPeloId(corrida.getId()) != null) {
            System.out.println("Erro: Já existe uma corrida com este ID.");
            return false;
        }
        return todasAsCorridas.add(corrida);
    }

    public Corrida recuperarCorridaPeloId(long id) {
        for (Corrida c : todasAsCorridas) {
            if (c.getId() == id) {
                return c;
            }
        }
        return null;
    }

    public ArrayList<Corrida> recuperarCorridasDeUmPassageiro(String emailPassageiro) {
        Passageiro p = recuperarPassageiroPeloEmail(emailPassageiro);
        if (p == null) {
            return null;
        }

        ArrayList<Corrida> corridasDoPassageiro = new ArrayList<>();
        for (Corrida c : todasAsCorridas) {
            if (c.getPassageiro().getEmail().equals(emailPassageiro)) {
                corridasDoPassageiro.add(c);
            }
        }
        return corridasDoPassageiro;
    }

    public ArrayList<Corrida> getTodasAsCorridas() {
        return todasAsCorridas;
    }

    public void setTodasAsCorridas(ArrayList<Corrida> todasAsCorridas) {
        this.todasAsCorridas = todasAsCorridas;
    }
}