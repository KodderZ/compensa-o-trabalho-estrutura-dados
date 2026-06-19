package TrabalhoEstruturaDeDados;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Aluno[] turma = new Aluno[100];
        int totalAlunos = 0;
        int opcao = 0;

        while (opcao != 5) {

            System.out.println("\n--- MENU DE OPÇÕES ---");
            System.out.println("1. Cadastrar Alunos");
            System.out.println("2. Relatório por Nome (Crescente)");
            System.out.println("3. Relatório por RA (Decrescente)");
            System.out.println("4. Relatório de Aprovados (Crescente por Nome)");
            System.out.println("5. Encerrar");
            System.out.print("Escolha uma opção: ");

            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {

                case 1:

                    if (totalAlunos >= turma.length) {
                        System.out.println("Limite máximo de alunos atingido!");
                        break;
                    }

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();

                    System.out.print("RA: ");
                    int ra = scanner.nextInt();

                    System.out.print("Idade: ");
                    int idade = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Sexo: ");
                    String sexo = scanner.nextLine();

                    System.out.print("Média: ");
                    double media = scanner.nextDouble();
                    scanner.nextLine();

                    turma[totalAlunos] = new Aluno(nome, ra, idade, sexo, media);
                    totalAlunos++;

                    System.out.println("Aluno cadastrado com sucesso!");
                    break;

                case 2:

                    for (int i = 0; i < totalAlunos - 1; i++) {
                        for (int j = 0; j < totalAlunos - 1 - i; j++) {

                            if (turma[j].getNome()
                                    .compareToIgnoreCase(turma[j + 1].getNome()) > 0) {

                                Aluno temp = turma[j];
                                turma[j] = turma[j + 1];
                                turma[j + 1] = temp;
                            }
                        }
                    }

                    System.out.println("\n--- RELATÓRIO POR NOME (A-Z) ---");

                    for (int i = 0; i < totalAlunos; i++) {
                        turma[i].exibirDados();
                    }

                    break;

                case 3:

                    for (int i = 0; i < totalAlunos - 1; i++) {

                        int maxIdx = i;

                        for (int j = i + 1; j < totalAlunos; j++) {

                            if (turma[j].getRa() > turma[maxIdx].getRa()) {
                                maxIdx = j;
                            }
                        }

                        Aluno temp = turma[maxIdx];
                        turma[maxIdx] = turma[i];
                        turma[i] = temp;
                    }

                    System.out.println("\n--- RELATÓRIO POR RA (MAIOR PARA MENOR) ---");

                    for (int i = 0; i < totalAlunos; i++) {
                        turma[i].exibirDados();
                    }

                    break;

                case 4:

                    for (int i = 0; i < totalAlunos - 1; i++) {
                        for (int j = 0; j < totalAlunos - 1 - i; j++) {

                            if (turma[j].getNome()
                                    .compareToIgnoreCase(turma[j + 1].getNome()) > 0) {

                                Aluno temp = turma[j];
                                turma[j] = turma[j + 1];
                                turma[j + 1] = temp;
                            }
                        }
                    }

                    System.out.println("\n--- RELATÓRIO DE APROVADOS ---");

                    boolean encontrou = false;

                    for (int i = 0; i < totalAlunos; i++) {

                        if (turma[i].getResultado().equals("Aprovado")) {
                            turma[i].exibirDados();
                            encontrou = true;
                        }
                    }

                    if (!encontrou) {
                        System.out.println("Nenhum aluno aprovado.");
                    }

                    break;

                case 5:

                    System.out.println("Finalizando a execução do sistema...");
                    break;

                default:

                    System.out.println("Opção inválida! Tente novamente.");
            }
        }

        scanner.close();
    }
}