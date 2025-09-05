import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Turma turma = new Turma("1 Ano B");

        int opcao;

        do {
            System.out.println("===== MENU SISTEMA ESCOLAR =====");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Listar alunos");
            System.out.println("3 - Buscar aluno por matrícula");
            System.out.println("4 - Remover aluno");
            System.out.println("5 - Calcular média da turma");
            System.out.println("6 - Relatórios");
            System.out.println("0 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();
            sc.nextLine();

            switch (opcao) {
                case 1:
                    System.out.print("Nome do aluno: ");
                    String nome = sc.nextLine();

                    System.out.print("Matrícula: ");
                    int matricula = sc.nextInt();

                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();

                    Aluno novo = new Aluno(nome, matricula, nota);
                    turma.adicionarAluno(novo);
                    break;

                case 2:
                    System.out.println("--- Lista de Alunos ---");
                    turma.listarAlunos();
                    break;

                case 3:
                    System.out.print("Digite a matrícula para buscar: ");
                    int matBusca = sc.nextInt();
                    Aluno encontrado = turma.buscarAlunoPorMatricula(matBusca);
                    if (encontrado != null) {
                        encontrado.exibirInfo();
                    } else {
                        System.out.println("Aluno não encontrado.");
                    }
                    break;

                case 4:
                    System.out.print("Digite a matrícula para remover: ");
                    int matRemover = sc.nextInt();
                    turma.removerAluno(matRemover);
                    break;

                case 5:
                    double media = turma.calcularMediaTurma();
                    System.out.println("Média da turma: " + media);
                    break;
                case 6:
                    System.out.println("--- Relatórios ---");

                    Aluno maior = turma.alunoMaiorNota();
                    if (maior != null) {
                        System.out.println("Aluno com MAIOR nota:");
                        maior.exibirInfo();
                    } else {
                        System.out.println("Nenhum aluno cadastrado.");
                    }

                    Aluno menor = turma.alunoMenorNota();
                    if (menor != null) {
                        System.out.println("Aluno com MENOR nota:");
                        menor.exibirInfo();
                    }

                    System.out.println("Total de alunos: " + turma.quantidadeAlunos());
                    break;


                case 0:
                    System.out.println("Encerrando o sistema...");
                    break;

                default:
                    System.out.println("Opção inválida, tente novamente.");
            }
        } while (opcao != 0);

        sc.close();
    }
}


