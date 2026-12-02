package service;

import model.*;
import java.util.ArrayList;
import java.util.List;

public class SistemaEducacional {
    private List<Aluno> alunos;
    private List<Professor> professores;
    private List<Curso> cursos;
    private List<Turma> turmas;
    private List<Usuario> usuarios;

    public SistemaEducacional() {
        this.alunos = new ArrayList<>();
        this.professores = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    // Métodos para gerenciar entidades
    public void adicionarAluno(Aluno aluno) {
        if (aluno != null && !alunos.contains(aluno)) {
            alunos.add(aluno);
            System.out.println("Aluno " + aluno.getNome() + " cadastrado com sucesso.");
        }
    }

    public void adicionarProfessor(Professor professor) {
        if (professor != null && !professores.contains(professor)) {
            professores.add(professor);
            System.out.println("Professor " + professor.getNome() + " cadastrado com sucesso.");
        }
    }

    public void adicionarCurso(Curso curso) {
        if (curso != null && !cursos.contains(curso)) {
            cursos.add(curso);
            System.out.println("Curso " + curso.getNome() + " cadastrado com sucesso.");
        }
    }

    public void criarTurma(Turma turma) {
        if (turma != null && !turmas.contains(turma)) {
            turmas.add(turma);
            System.out.println("Turma " + turma.getCodigo() + " criada com sucesso.");
        }
    }

    public void adicionarAlunoTurma(String codigoTurma, Aluno aluno) {
        Turma turma = encontrarTurma(codigoTurma);
        if (turma != null) {
            turma.adicionarAluno(aluno);
        } else {
            System.out.println("Turma não encontrada.");
        }
    }

    public void removerAlunoTurma(String codigoTurma, Aluno aluno) {
        Turma turma = encontrarTurma(codigoTurma);
        if (turma != null) {
            turma.removerAluno(aluno);
        } else {
            System.out.println("Turma não encontrada.");
        }
    }

    public void atribuirNotaAluno(String matriculaAluno, Avaliacao avaliacao, double nota) {
        Aluno aluno = encontrarAluno(matriculaAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        avaliacao.atribuirNota(nota);
    }

    // Métodos de busca
    public Aluno encontrarAluno(String matricula) {
        for (Aluno aluno : alunos) {
            if (aluno.getMatricula().equals(matricula)) {
                return aluno;
            }
        }
        return null;
    }

    public Professor encontrarProfessor(String registro) {
        for (Professor professor : professores) {
            if (professor.getRegistro().equals(registro)) {
                return professor;
            }
        }
        return null;
    }

    public Curso encontrarCurso(String codigo) {
        for (Curso curso : cursos) {
            if (curso.getCodigo().equals(codigo)) {
                return curso;
            }
        }
        return null;
    }

    public Turma encontrarTurma(String codigo) {
        for (Turma turma : turmas) {
            if (turma.getCodigo().equals(codigo)) {
                return turma;
            }
        }
        return null;
    }

    // Relatórios
    public void gerarRelatorioAluno(String matricula) {
        Aluno aluno = encontrarAluno(matricula);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        System.out.println("=== Relatório do Aluno ===");
        System.out.println("Nome: " + aluno.getNome());
        System.out.println("Matrícula: " + aluno.getMatricula());
        System.out.println("Curso: " + aluno.getCurso());
        System.out.println("==========================");
    }

    public void gerarRelatorioProfessor(String registro) {
        Professor professor = encontrarProfessor(registro);
        if (professor == null) {
            System.out.println("Professor não encontrado.");
            return;
        }
        System.out.println("=== Relatório do Professor ===");
        System.out.println("Nome: " + professor.getNome());
        System.out.println("Especialidade: " + professor.getEspecialidade());
        System.out.println("Registro: " + professor.getRegistro());
        System.out.println("==========================");
    }

    public void gerarRelatorioCurso(String codigo) {
        Curso curso = encontrarCurso(codigo);
        if (curso == null) {
            System.out.println("Curso não encontrado.");
            return;
        }
        curso.detalharCurso();
    }

    public void gerarRelatorioTurma(String codigo) {
        Turma turma = encontrarTurma(codigo);
        if (turma == null) {
            System.out.println("Turma não encontrada.");
            return;
        }
        turma.mostrarResumo();
    }

    // Autenticação
    public Usuario autenticarUsuario(String login, String senha) {
        for (Usuario usuario : usuarios) {
            if (usuario.autenticar(login, senha)) {
                return usuario;
            }
        }
        return null;
    }

    public void adicionarUsuario(Usuario usuario) {
        if (usuario != null && !usuarios.contains(usuario)) {
            usuarios.add(usuario);
            System.out.println("Usuário " + usuario.getNome() + " cadastrado com sucesso.");
        }
    }
}