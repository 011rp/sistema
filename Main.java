import java.util.*;
import java.io.*;

class Usuario {
    String nome;
    int idade;
    String cpf;
}

class Evento {
    String nome;
    String endereco;
    String categoria;
    String horario;
    String descricao;
}

public class Main {

    static Scanner teclado = new Scanner(System.in);
    static Usuario usuario = new Usuario();
    static ArrayList<Evento> eventos = new ArrayList<>();

    public static void main(String[] args) {

        System.out.println("Sistema simples de eventos");

        carregarEventos();

        int opcao;

        do {
            System.out.println("\nMENU");
            System.out.println("1 - Cadastrar usuario");
            System.out.println("2 - Cadastrar evento");
            System.out.println("3 - Listar eventos");
            System.out.println("4 - Participar de evento");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            opcao = teclado.nextInt();
            teclado.nextLine();

            switch (opcao) {
                case 1:
                    cadastrarUsuario();
                    break;
                case 2:
                    cadastrarEvento();
                    break;
                case 3:
                    listarEventos();
                    break;
                case 4:
                    participarEvento();
                    break;
            }

        } while (opcao != 0);
    }

    static void cadastrarUsuario() {
        System.out.print("Nome: ");
        usuario.nome = teclado.nextLine();

        System.out.print("Idade: ");
        usuario.idade = teclado.nextInt();
        teclado.nextLine();

        System.out.print("CPF: ");
        usuario.cpf = teclado.nextLine();

        System.out.println("Usuario cadastrado.");
    }

    static void cadastrarEvento() {
        Evento e = new Evento();

        System.out.print("Nome do evento: ");
        e.nome = teclado.nextLine();

        System.out.print("Endereco: ");
        e.endereco = teclado.nextLine();

        System.out.print("Categoria: ");
        e.categoria = teclado.nextLine();

        System.out.print("Horario (ex: 10, 15, 20): ");
        e.horario = teclado.nextLine();

        System.out.print("Descricao: ");
        e.descricao = teclado.nextLine();

        eventos.add(e);
        salvarEventos();

        System.out.println("Evento cadastrado.");
    }

    static void listarEventos() {
        if (eventos.isEmpty()) {
            System.out.println("Nenhum evento cadastrado.");
            return;
        }

        for (int i = 0; i < eventos.size(); i++) {
            Evento e = eventos.get(i);

            System.out.println("\nEvento " + (i + 1));
            System.out.println("Nome: " + e.nome);
            System.out.println("Endereco: " + e.endereco);
            System.out.println("Categoria: " + e.categoria);
            System.out.println("Horario: " + e.horario);
            System.out.println("Descricao: " + e.descricao);
        }
    }

    static void participarEvento() {
        if (eventos.isEmpty()) {
            System.out.println("Nao ha eventos.");
            return;
        }

        listarEventos();

        System.out.print("Escolha o numero do evento: ");
        int escolha = teclado.nextInt();
        teclado.nextLine();

        if (escolha > 0 && escolha <= eventos.size()) {
            Evento e = eventos.get(escolha - 1);
            System.out.println("Voce escolheu participar de: " + e.nome);
        } else {
            System.out.println("Opcao invalida.");
        }
    }

    static void salvarEventos() {
        try {
            FileWriter writer = new FileWriter("events.data");

            for (Evento e : eventos) {
                writer.write(e.nome + ";" +
                             e.endereco + ";" +
                             e.categoria + ";" +
                             e.horario + ";" +
                             e.descricao + "\n");
            }

            writer.close();

        } catch (Exception e) {
            System.out.println("Erro ao salvar.");
        }
    }

    static void carregarEventos() {
        try {
            File file = new File("events.data");

            if (!file.exists()) return;

            Scanner leitor = new Scanner(file);

            while (leitor.hasNextLine()) {
                String linha = leitor.nextLine();
                String[] partes = linha.split(";");

                Evento e = new Evento();
                e.nome = partes[0];
                e.endereco = partes[1];
                e.categoria = partes[2];
                e.horario = partes[3];
                e.descricao = partes[4];

                eventos.add(e);
            }

            leitor.close();

        } catch (Exception e) {
            System.out.println("Erro ao carregar.");
        }
    }
}