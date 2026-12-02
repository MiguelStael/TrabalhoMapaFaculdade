package ui;

import model.*;
import service.SistemaEducacional;

public class TestSystem {
    public static void main(String[] args) {
        SistemaEducacional sistema = new SistemaEducacional();

        // Fase 1: Modelagem Inicial - Cadastrar entidades básicas
        System.out.println("\n=== FASE 1: MODELAGEM INICIAL ===");

        // Cadastrar Aluno
        Aluno aluno1 = new Aluno("João Silva", "2023001", "Engenharia");
        sistema.adicionarAluno(aluno1);

        // Cadastrar Professor
        Professor professor1 = new Professor("Dr. Maria Souza", "MAT001", "Java");
        sistema.adicionarProfessor(professor1);

        // Cadastrar Curso Presencial
        Curso curso1 = new CursoPresencial("Java Básico", "JAVA01", 40.0, "Sala 101");
        sistema.adicionarCurso(curso1);
        curso1.detalharCurso();

        // Cadastrar Curso EAD
        Curso curso2 = new CursoEAD("Python Avançado", "PYTH02", 60.0, "Plataforma Virtual");
        sistema.adicionarCurso(curso2);
        curso2.detalharCurso();

        // Instanciar e validar objetos
        System.out.println("\nValidação de atributos:");
        System.out.println("Aluno: " + aluno1.getNome() + ", Matrícula: " + aluno1.getMatricula());
        System.out.println("Professor: " + professor1.getNome() + ", Registro: " + professor1.getRegistro());
        System.out.println("Curso: " + curso1.getNome() + ", Carga: " + curso1.getCargaHoraria());

        // Fase 2: Estrutura Acadêmica - Turmas e relacionamentos
        System.out.println("\n=== FASE 2: ESTRUTURA ACADÊMICA ===");

        Turma turma1 = new Turma("TURMA01", professor1, curso1);
        sistema.criarTurma(turma1);
        turma1.adicionarAluno(aluno1);
        turma1.mostrarResumo();

        Aluno aluno2 = new Aluno("Maria Oliveira", "2023002", "Engenharia");
        sistema.adicionarAluno(aluno2);
        turma1.adicionarAluno(aluno2);
        turma1.mostrarResumo();

        turma1.removerAluno(aluno1);
        turma1.mostrarResumo();

        // Fase 3: Controle de Avaliações - Encapsulamento
        System.out.println("\n=== FASE 3: CONTROLE DE AVALIAÇÕES ===");

        Avaliacao avaliacao1 = new Avaliacao("Prova Final");
        sistema.atribuirNotaAluno(aluno2.getMatricula(), avaliacao1, 8.5);

        try {
            avaliacao1.atribuirNota(11.0); // Testando validação
        } catch (Exception e) {
            System.out.println("Erro: " + e.getMessage());
        }

        // Fase 4: Herança e Polimorfismo
        System.out.println("\n=== FASE 4: HERANÇA E POLIMORFISMO ===");
        System.out.println("\nDetalhes Curso Presencial:");
        curso1.detalharCurso();
        System.out.println("\nDetalhes Curso EAD:");
        curso2.detalharCurso();

        // Fase 5: Autenticação e Perfis
        System.out.println("\n=== FASE 5: AUTENTICAÇÃO E PERFIS ===");

        AlunoUsuario alunoUser = new AlunoUsuario("Aluno User", "aluno", "123", "2023003", "Engenharia");
        sistema.adicionarUsuario(alunoUser);

        ProfessorUsuario professorUser = new ProfessorUsuario("Prof User", "prof", "456", "Orientação", "PROF02");
        sistema.adicionarUsuario(professorUser);

        AdministradorUsuario adminUser = new AdministradorUsuario("Admin User", "admin", "789");
        sistema.adicionarUsuario(adminUser);

        System.out.println("\nTestando autenticação:");
        Usuario usuario1 = sistema.autenticarUsuario("aluno", "123");
        System.out.println("Autenticado: " + (usuario1 != null ? usuario1.getNome() : "Falhou"));

        // Fase 6: Relatórios e Estatísticas
        System.out.println("\n=== FASE 6: RELATÓRIOS E ESTATÍSTICAS ===");
        sistema.gerarRelatorioAluno("2023002");
        sistema.gerarRelatorioProfessor("MAT001");
        sistema.gerarRelatorioCurso("JAVA01");
        sistema.gerarRelatorioTurma("TURMA01");

        // Fase 7: Menu interativo de demonstração
        System.out.println("\n=== FASE 7: MENU INTERATIVO ===");
        System.out.println("Sistema pronto para uso interativo via MenuPrincipal.java");
    }
}