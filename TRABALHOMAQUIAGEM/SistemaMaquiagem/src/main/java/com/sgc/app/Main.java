package main.java.com.sgc.app;

import java.util.ArrayList;
import java.util.Scanner;

import main.java.com.sgc.modelos.Maquiagem;

public class Main {

    private static ArrayList<Maquiagem> maquiagens = new ArrayList<>();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        boolean executando = true;

        while (executando) {
            exibirMenu();
            int opcao = scanner.nextInt();
            scanner.nextLine(); // limpar buffer

            switch (opcao) {
                case 1 -> cadastrarMaquiagem();
                case 2 -> listarMaquiagens();
                case 3 -> buscarMaquiagem();
                case 0 -> executando = false;
                default -> System.out.println("Opção inválida!");
            }
        }

        scanner.close();
        System.out.println("Sistema encerrado.");
    }

    private static void exibirMenu() {
        System.out.println("\n=== SISTEMA DE MAQUIAGENS ===");
        System.out.println("1 - Cadastrar Maquiagem");
        System.out.println("2 - Listar Maquiagens");
        System.out.println("3 - Buscar Maquiagem por nome");
        System.out.println("0 - Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void cadastrarMaquiagem() {
        System.out.println("\n=== CADASTRAR MAQUIAGEM ===");

        System.out.print("Nome: ");
        String nome = scanner.nextLine();

        System.out.print("Marca: ");
        String marca = scanner.nextLine();

        System.out.print("Ano de Lançamento: ");
        int anoLancamento = scanner.nextInt();

        System.out.print("Preço: ");
        double preco = scanner.nextDouble();
        scanner.nextLine();

        Maquiagem maquiagem = new Maquiagem(nome, marca, anoLancamento, preco);
        maquiagens.add(maquiagem);

        System.out.println("Maquiagem cadastrada com sucesso!");
    }

    private static void listarMaquiagens() {
        System.out.println("\n=== LISTA DE MAQUIAGENS ===");

        if (maquiagens.isEmpty()) {
            System.out.println("Nenhuma maquiagem cadastrada.");
            return;
        }

        for (Maquiagem maquiagem : maquiagens) {
            System.out.println(maquiagem);
        }
    }

    private static void buscarMaquiagem() {
        System.out.println("\n=== BUSCAR MAQUIAGEM ===");

        if (maquiagens.isEmpty()) {
            System.out.println("Nenhuma maquiagem cadastrada.");
            return;
        }

        System.out.print("Digite o nome da maquiagem: ");
        String nomeBusca = scanner.nextLine();

        for (Maquiagem maquiagem : maquiagens) {
            if (maquiagem.getNome().equalsIgnoreCase(nomeBusca)) {
                System.out.println("Maquiagem encontrada:");
                System.out.println(maquiagem);
                return;
            }
        }

        System.out.println("Maquiagem não encontrada.");
    }
}