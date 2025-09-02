import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Scanner;
import com.thoughtworks.xstream.XStream;
import com.thoughtworks.xstream.io.xml.StaxDriver;


public class Main {
    private static final String NOME_ARQUIVO = "central.xml";
    private static CentralDeInformacoes central;
    private static Persistencia persistencia;
    private static Scanner scanner;

    public static void main(String[] args) {
        persistencia = new Persistencia();
        scanner = new Scanner(System.in);
        central = persistencia.recuperarCentral(NOME_ARQUIVO);
        System.out.println("Programa iniciado. Total de passageiros: " + central.getTodosOsPassageiros().size());
        System.out.println("Total de corridas: " + central.getTodasAsCorridas().size());

        String opcao = "";
        do {
            exibirMenu();
            opcao = scanner.nextLine();
            processarOpcao(opcao);
        } while (!opcao.equalsIgnoreCase("S"));

        System.out.println("Salvando dados e encerrando o programa...");
        persistencia.salvarCentral(central, NOME_ARQUIVO);
        scanner.close();
    }

    private static void exibirMenu() {
        System.out.println("\n--- MENU ---");
        System.out.println("1 - Novo passageiro");
        System.out.println("2 - Listar todos os passageiros");
        System.out.println("3 - Exibir informações de um passageiro específico");
        System.out.println("4 - Nova corrida");
        System.out.println("5 - Listar todas as corridas");
        System.out.println("6 - Listar corridas de um passageiro");
        System.out.println("S - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void processarOpcao(String opcao) {
        switch (opcao.toUpperCase()) {
            case "1": cadastrarNovoPassageiro(); break;
            case "2": listarTodosPassageiros(); break;
            case "3": exibirPassageiroEspecifico(); break;
            case "4": cadastrarNovaCorrida(); break;
            case "5": listarTodasCorridas(); break;
            case "6": listarCorridasPassageiro(); break;
            case "S": break;
            default: System.out.println("Opção inválida. Tente novamente.");
        }
    }

    private static void cadastrarNovaCorrida() {
        System.out.print("\n--- Cadastro de Nova Corrida ---");
        System.out.print("\nDigite o e-mail do passageiro solicitante: ");
        String emailPassageiro = scanner.nextLine();

        Passageiro passageiro = central.recuperarPassageiroPeloEmail(emailPassageiro);
        if (passageiro == null) {
            System.out.println("Erro: Passageiro não encontrado. O cadastro da corrida foi cancelado.");
            return;
        }

        System.out.print("Endereço de partida: ");
        String partida = scanner.nextLine();
        System.out.print("Endereço de destino: ");
        String destino = scanner.nextLine();

        Corrida novaCorrida = new Corrida(partida, destino, passageiro);
        if (central.adicionarCorrida(novaCorrida)) {
            System.out.println("Corrida cadastrada com sucesso! ID: " + novaCorrida.getId());
            persistencia.salvarCentral(central, NOME_ARQUIVO);
        } else {
            System.out.println("Não foi possível cadastrar a corrida.");
        }
    }

    private static void listarTodasCorridas() {
        System.out.println("\n--- Lista de Todas as Corridas ---");
        if (central.getTodasAsCorridas().isEmpty()) {
            System.out.println("Nenhuma corrida cadastrada.");
        } else {
            for (Corrida c : central.getTodasAsCorridas()) {
                System.out.println(c);
            }
        }
    }

    private static void listarCorridasPassageiro() {
        System.out.print("\n--- Listar Corridas de um Passageiro ---");
        System.out.print("\nDigite o e-mail do passageiro: ");
        String email = scanner.nextLine();

        ArrayList<Corrida> corridas = central.recuperarCorridasDeUmPassageiro(email);

        if (corridas == null) {
            System.out.println("Passageiro com o e-mail " + email + " não encontrado.");
        } else if (corridas.isEmpty()) {
            System.out.println("Nenhuma corrida encontrada para este passageiro.");
        } else {
            System.out.println("Corridas para o passageiro " + email + ":");
            for (Corrida c : corridas) {
                System.out.println("- " + c.getEnderecoPartida() + " -> " + c.getEnderecoDestino() + " (ID: " + c.getId() + ")");
            }
        }
    }

    private static void cadastrarNovoPassageiro() { }
    private static void listarTodosPassageiros() { }
    private static void exibirPassageiroEspecifico() { }
}