package Aplicacao;

import Entidades.Aluno;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Scanner;

public class SistemaAlunos {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Map<String, Aluno> alunos = new HashMap<>();
        int opcao;

        do {
            System.out.println("\n======================== Sistema de Alunos ==========================");
            System.out.println("1 - Cadastrar aluno");
            System.out.println("2 - Buscara aluno");
            System.out.println("3 - Atualizar aluno");
            System.out.println("4 - Remover aluno");
            System.out.println("5 - Listar alunos");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();
            sc.nextLine();
            switch (opcao){
                //cadastrar aluno
                case 1:
                    System.out.print("Digite a matrícula do Aluno: ");
                    String matricula = sc.nextLine();
                    if (alunos.containsKey(matricula)) {
                        System.out.println("Aluno já está cadastrado no sistema");
                    }

                    System.out.print("Nome: ");
                    String nome = sc.nextLine();

                    System.out.print("Nota: ");
                    double nota = sc.nextDouble();
                    int tamanho = alunos.size();

                    Aluno novoAluno = new Aluno(matricula, nome, nota);

                    if (!novoAluno.isValido()) {
                        System.out.println("Dados inválidos! Cadastro não realizado.");
                        break;
                    }
                    alunos.put(novoAluno.getMatricula(), novoAluno);
                    break;
                case 2:
                    System.out.print("Matricula: ");
                    matricula = sc.nextLine();
                    Aluno aluno = alunos.get(matricula);
                    if(aluno != null) {
                        System.out.println("Matricula: " + aluno.getMatricula() );
                        System.out.println("Nome: " +  aluno.getNome());
                        System.out.println("Nota: " +  aluno.getNota());
                        System.out.println("Status: " +  aluno.verificarAprovação(aluno.getNota()));

                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;
                case 3:
                    System.out.print("Matricula: ");
                    matricula = sc.nextLine();
                    aluno = alunos.get(matricula);
                    if(aluno != null) {
                        System.out.print("Novo nome: ");
                        aluno.setNome(sc.nextLine());
                        System.out.print("Nova nota: ");
                        aluno.setNota(sc.nextDouble());
                        System.out.println("Aluno atualizado !");
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;
                case 4:
                    System.out.print("Matricula: ");
                    matricula = sc.nextLine();
                    if(alunos.remove(matricula) != null) {
                        System.out.print("Aluno removido! ");
                    } else {
                        System.out.println("Aluno não encontrado!");
                    }
                    break;
                case 5:
                    if (alunos.isEmpty()){
                        System.out.println("Nenhum aluno cadastrado");
                    } else{
                        for (Aluno a : alunos.values()){
                            System.out.println(a);
                        }
                    }

                    break;
                case 0:
                    System.out.println("Encerrando ...");
                    break;
                default:
                    System.out.println("Opcão invalida");
                    break;

            }
        } while (opcao != 0);

        sc.close();

    }
}
