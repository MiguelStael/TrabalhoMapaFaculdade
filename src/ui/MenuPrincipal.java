package ui;

import model.*;
import service.SistemaEducacional;
import java.util.Scanner;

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

        Aluno aluno = new Aluno(nome, matricula, curso);
        AlunoUsuario usuario = new AlunoUsuario(nome, login, senha, matricula, curso);
        sistema.adicionarAluno(aluno);
        sistema.adicionarUsuario(usuario);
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

        Professor professor = new Professor(nome, especialidade, registro);
        ProfessorUsuario usuario = new ProfessorUsuario(nome, login, senha, especialidade, registro);
        sistema.adicionarProfessor(professor);
        sistema.adicionarUsuario(usuario);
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
        System.out.println("1. Adicionar Aluno");
        System.out.println("2. Remover Aluno");
        int opcao = Integer.parseInt(scanner.nextLine());

        if (opcao == 1) {
            System.out.print("Matrícula do Aluno: ");
            String matricula = scanner.nextLine();
            Aluno aluno = sistema.encontrarAluno(matricula);
            if (aluno != null) {
                sistema.adicionarAlunoTurma(codigoTurma, aluno);
            } else {
                System.out.println("Aluno não encontrado.");
            }
        } else if (opcao == 2) {
            System.out.print("Matrícula do Aluno: ");
            String matricula = scanner.nextLine();
            Aluno aluno = sistema.encontrarAluno(matricula);
            if (aluno != null) {
                sistema.removerAlunoTurma(codigoTurma, aluno);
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

        Avaliacao avaliacao = new Avaliacao(descricao);
        sistema.atribuirNotaAluno(matricula, avaliacao, nota);
    }

    private void gerarRelatorios() {
        System.out.println("\n--- Gerar Relatórios ---");
        System.out.println("1. Relatório de Aluno");
        System.out.println("2. Relatório de Professor");
        System.out.println("3. Relatório de Curso");
        System.out.println("4. Relatório de Turma");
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
            if (usuario instanceof AlunoUsuario) {
                System.out.println("Acesso: Aluno");
            } else if (usuario instanceof ProfessorUsuario) {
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
        // Implementação simplificada para demonstração
        System.out.println("Função administrativa implementada com sucesso!");
    }

    public static void main(String[] args) {
        SistemaEducacional sistema = new SistemaEducacional();
        MenuPrincipal menu = new MenuPrincipal(sistema);
        menu.exibirMenu();
    }
}