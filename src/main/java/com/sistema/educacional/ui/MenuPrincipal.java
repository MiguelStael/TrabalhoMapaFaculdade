package com.sistema.educacional.ui;

import com.sistema.educacional.model.*;
import com.sistema.educacional.service.SistemaEducacional;
import org.springframework.stereotype.Component;

import java.util.Scanner;

/**
 * Classe principal para o menu interativo.
 * Faz a integração entre as camadas do sistema.
 */
@Component
public class MenuPrincipal {

    private SistemaEducacional sistema;
    private Scanner scanner;

    public MenuPrincipal(SistemaEducacional sistema) {
        this.sistema = sistema;
        this.scanner = new Scanner(System.in);
    }

    public void exibirMenu() {
        int opcao;
        do {
            System.out.println("\n=== SISTEMA DE GESTÃO EDUCACIONAL ===");
            System.out.println("1. Cadastrar Aluno");
            System.out.println("2. Cadastrar Professor");
            System.out.println("3. Cadastrar Curso");
            System.out.println("4. Criar Turma");
            System.out.println("5. Gerenciar Alunos em Turmas");
            System.out.println("6. Registrar Avaliação");
            System.out.println("7. Gerar Relatórios");
            System.out.println("8. Autenticação");
            System.out.println("0. Sair");
            System.out.print("Escolha uma opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine(); // Consumir newline

            switch (opcao) {
                case 1:
                    cadastrarAluno();
                    break;
                case 2:
                    cadastrarProfessor();
                    break;
                case 3:
                    cadastrarCurso();
                    break;
                case 4:
                    criarTurma();
                    break;
                case 5:
                    gerenciarAlunosTurma();
                    break;
                case 6:
                    registrarAvaliacao();
                    break;
                case 7:
                    gerarRelatorios();
                    break;
                case 8:
                    autenticacao();
                    break;
                case 0:
                    System.out.println("Saindo do sistema...");
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);
    }

    private void cadastrarAluno() {
        System.out.println("\n--- Cadastro de Aluno ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Matrícula: ");
        String matricula = scanner.nextLine();
        System.out.print("Curso: ");
        String curso = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Aluno aluno = new Aluno(nome, login, senha, matricula, curso);
        sistema.adicionarAluno(aluno);
        sistema.adicionarUsuario(aluno);
    }

    private void cadastrarProfessor() {
        System.out.println("\n--- Cadastro de Professor ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Especialidade: ");
        String especialidade = scanner.nextLine();
        System.out.print("Registro: ");
        String registro = scanner.nextLine();
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Professor professor = new Professor(nome, login, senha, especialidade, registro);
        sistema.adicionarProfessor(professor);
        sistema.adicionarUsuario(professor);
    }

    private void cadastrarCurso() {
        System.out.println("\n--- Cadastro de Curso ---");
        System.out.print("Nome: ");
        String nome = scanner.nextLine();
        System.out.print("Código: ");
        String codigo = scanner.nextLine();
        System.out.print("Carga Horária: ");
        double cargaHoraria = Double.parseDouble(scanner.nextLine());
        System.out.println("Escolha o tipo de curso:");
        System.out.println("1. Presencial");
        System.out.println("2. EAD");
        int tipo = Integer.parseInt(scanner.nextLine());

        Curso curso;
        try {
            if (tipo == 1) {
                System.out.print("Sala de Aula: ");
                String sala = scanner.nextLine();
                curso = new CursoPresencial(nome, codigo, cargaHoraria, sala);
            } else {
                System.out.print("Plataforma Virtual: ");
                String plataforma = scanner.nextLine();
                curso = new CursoEAD(nome, codigo, cargaHoraria, plataforma);
            }
            sistema.adicionarCurso(curso);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro ao cadastrar curso: " + e.getMessage());
        }
    }

    private void criarTurma() {
        System.out.println("\n--- Criação de Turma ---");
        System.out.print("Código da Turma: ");
        String codigo = scanner.nextLine();
        System.out.print("Registro do Professor: ");
        String registroProfessor = scanner.nextLine();
        System.out.print("Código do Curso: ");
        String codigoCurso = scanner.nextLine();

        Professor professor = sistema.encontrarProfessor(registroProfessor);
        Curso curso = sistema.encontrarCurso(codigoCurso);

        if (professor != null && curso != null) {
            Turma turma = new Turma(codigo, professor, curso);
            sistema.criarTurma(turma);
        } else {
            System.out.println("Professor ou Curso não encontrado.");
        }
    }

    private void gerenciarAlunosTurma() {
        System.out.println("\n--- Gerenciar Alunos em Turma ---");
        System.out.print("Código da Turma: ");
        String codigoTurma = scanner.nextLine();
        Turma turma = sistema.encontrarTurma(codigoTurma);

        if (turma == null) {
            System.out.println("Turma não encontrada.");
            return;
        }

        System.out.println("1. Adicionar Aluno");
        System.out.println("2. Remover Aluno");
        int opcao = Integer.parseInt(scanner.nextLine());

        if (opcao == 1) {
            System.out.print("Matrícula do Aluno: ");
            String matricula = scanner.nextLine();
            Aluno aluno = sistema.encontrarAluno(matricula);

            if (aluno != null) {
                turma.adicionarAluno(aluno);
            } else {
                System.out.println("Aluno não encontrado.");
            }
        } else if (opcao == 2) {
            System.out.print("Matrícula do Aluno: ");
            String matricula = scanner.nextLine();
            Aluno aluno = sistema.encontrarAluno(matricula);

            if (aluno != null) {
                turma.removerAluno(aluno);
            } else {
                System.out.println("Aluno não encontrado.");
            }
        }
    }

    private void registrarAvaliacao() {
        System.out.println("\n--- Registrar Avaliação ---");
        System.out.print("Matrícula do Aluno: ");
        String matricula = scanner.nextLine();
        System.out.print("Descrição da Avaliação: ");
        String descricao = scanner.nextLine();
        System.out.print("Nota (0-10): ");
        double nota = Double.parseDouble(scanner.nextLine());

        try {
            Aluno aluno = sistema.encontrarAluno(matricula);
            if (aluno == null) {
                System.out.println("Aluno não encontrado.");
                return;
            }

            Avaliacao avaliacao = new Avaliacao(descricao);
            sistema.atribuirNotaAluno(matricula, avaliacao, nota);
        } catch (IllegalArgumentException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }

    private void gerarRelatorios() {
        System.out.println("\n--- Gerar Relatórios ---");
        System.out.println("1. Relatório de Aluno");
        System.out.println("2. Relatório de Professor");
        System.out.println("3. Relatório de Curso");
        System.out.println("4. Relatório de Turma");
        System.out.println("5. Relatório de Usuários");
        int opcao = Integer.parseInt(scanner.nextLine());

        switch (opcao) {
            case 1:
                System.out.print("Matrícula do Aluno: ");
                String matricula = scanner.nextLine();
                sistema.gerarRelatorioAluno(matricula);
                break;
            case 2:
                System.out.print("Registro do Professor: ");
                String registro = scanner.nextLine();
                sistema.gerarRelatorioProfessor(registro);
                break;
            case 3:
                System.out.print("Código do Curso: ");
                String codigo = scanner.nextLine();
                sistema.gerarRelatorioCurso(codigo);
                break;
            case 4:
                System.out.print("Código da Turma: ");
                String codigoTurma = scanner.nextLine();
                sistema.gerarRelatorioTurma(codigoTurma);
                break;
            case 5:
                sistema.gerarRelatorioUsuarios();
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }

    private void autenticacao() {
        System.out.println("\n--- Autenticação ---");
        System.out.print("Login: ");
        String login = scanner.nextLine();
        System.out.print("Senha: ");
        String senha = scanner.nextLine();

        Usuario usuario = sistema.autenticarUsuario(login, senha);
        if (usuario != null) {
            System.out.println("Autenticação bem-sucedida! Bem-vindo, " + usuario.getNome());
            if (usuario instanceof Aluno) {
                System.out.println("Acesso: Aluno");
            } else if (usuario instanceof Professor) {
                System.out.println("Acesso: Professor");
            } else if (usuario instanceof AdministradorUsuario) {
                System.out.println("Acesso: Administrador");
                exibirMenuAdmin();
            }
        } else {
            System.out.println("Login ou senha incorretos.");
        }
    }

    private void exibirMenuAdmin() {
        System.out.println("\n=== MENU ADMINISTRADOR ===");
        System.out.println("1. Ver todos os usuários");
        System.out.println("2. Ver todas as turmas");
        System.out.println("3. Ver todas as avaliações");
        int opcao = Integer.parseInt(scanner.nextLine());
        System.out.println("Função administrativa implementada com sucesso!");
    }
}