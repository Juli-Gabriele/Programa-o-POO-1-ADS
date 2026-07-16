package com.poo.jgr_sistemaescola.CRUD;

import com.poo.jgr_sistemaescola.BO.JGR_EscolaBO;
import com.poo.jgr_sistemaescola.Models.*;
import java.util.List;
import java.util.Scanner;

public class JGR_CRUDEscola {

    private JGR_EscolaBO bo = new JGR_EscolaBO();

    public void executar(Scanner scanner) {
        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Listar todos os cursos");
            System.out.println("2 - Consultar curso completo (Curso > Turma > Aluno > Nota)");
            System.out.println("3 - Atualizar nota de um aluno");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
                opcao = -1;
                continue;
            }

            switch (opcao) {
                case 1 -> {
                    System.out.println("\n=== CURSOS CADASTRADOS ===");
                    List<JGR_Curso> cursos = bo.listarTodosCursos();
                    if (cursos.isEmpty()) {
                        System.out.println("Nenhum curso encontrado.");
                    } else {
                        cursos.forEach(System.out::println);
                    }
                }

                case 2 -> {
                    System.out.print("Informe o nome do curso: ");
                    String nome = scanner.nextLine();

                    List<JGR_Curso> resultado = bo.listarCursoCompleto(nome);

                    if (resultado.isEmpty()) {
                        System.out.println("Curso nao encontrado.");
                    } else {
                        imprimirCompleto(resultado);
                    }
                }

                case 3 -> {
                    System.out.print("Informe o nome do curso para consultar: ");
                    String nomeCurso = scanner.nextLine();

                    // Lista ANTES
                    System.out.println("\n=== DADOS ANTES DA ATUALIZACAO ===");
                    List<JGR_Curso> antes = bo.listarCursoCompleto(nomeCurso);
                    if (antes.isEmpty()) {
                        System.out.println("Curso nao encontrado.");
                        break;
                    }
                    imprimirCompleto(antes);

                    // Pede os dados
                    System.out.print("\nInforme o ID da nota que deseja atualizar: ");
                    int idNota;
                    double novoValor;
                    try {
                        idNota = Integer.parseInt(scanner.nextLine());
                        System.out.print("Informe o novo valor da nota: ");
                        novoValor = Double.parseDouble(scanner.nextLine());
                    } catch (NumberFormatException e) {
                        System.out.println("Valor invalido!");
                        break;
                    }

                    // Atualiza
                    boolean ok = bo.atualizarNota(idNota, novoValor);

                    // Lista DEPOIS
                    if (ok) {
                        System.out.println("\n=== DADOS APOS A ATUALIZACAO ===");
                        List<JGR_Curso> depois = bo.listarCursoCompleto(nomeCurso);
                        imprimirCompleto(depois);
                    } else {
                        System.out.println("Nota nao encontrada com esse ID.");
                    }
                }

                case 0 -> System.out.println("Encerrando sistema...");
                default -> System.out.println("Opcao invalida.");
            }

        } while (opcao != 0);
    }

    private void imprimirCompleto(List<JGR_Curso> cursos) {
        for (JGR_Curso c : cursos) {
            System.out.println("\nCURSO: " + c.getNome() + " (" + c.getDuracao() + " semestres)");
            System.out.println("=".repeat(50));

            for (JGR_Turma t : c.getTurmas()) {
                System.out.println("  TURMA: " + t.getNome() + " | Periodo: " + t.getPeriodo());

                for (JGR_Aluno a : t.getAlunos()) {
                    System.out.println("    ALUNO: [" + a.getId_aluno() + "] "
                        + a.getNome() + " | Matricula: " + a.getMatricula());

                    if (a.getNotas() != null && !a.getNotas().isEmpty()) {
                        for (JGR_Nota n : a.getNotas()) {
                            System.out.println("      NOTA: [ID:" + n.getId_nota() + "] "
                                + n.getDisciplina() + " -> " + n.getValor());
                        }
                    } else {
                        System.out.println("      (sem notas cadastradas)");
                    }
                }
            }
        }
    }
}
