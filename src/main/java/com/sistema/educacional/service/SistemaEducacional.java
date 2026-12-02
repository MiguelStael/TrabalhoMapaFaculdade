package com.sistema.educacional.service;

import com.sistema.educacional.model.*;
import com.sistema.educacional.repository.RepositorioDados;
import org.springframework.stereotype.Service;
import java.util.List;

/**
 * Classe de serviço que contém as regras de negócio do sistema.
 * Gerenciada pelo Spring (@Service).
 */
@Service
public class SistemaEducacional {

    private final RepositorioDados repositorioDados;

    public SistemaEducacional() {
        this.repositorioDados = new RepositorioDados();
    }

    public void adicionarAluno(Aluno aluno) {
        repositorioDados.adicionarAluno(aluno);
        System.out.println("Aluno " + aluno.getNome() + " cadastrado com sucesso.");
    }

    public void adicionarProfessor(Professor professor) {
        repositorioDados.adicionarProfessor(professor);
        System.out.println("Professor " + professor.getNome() + " cadastrado com sucesso.");
    }

    public void adicionarCurso(Curso curso) {
        repositorioDados.adicionarCurso(curso);
        System.out.println("Curso " + curso.getNome() + " cadastrado com sucesso.");
    }

    public void criarTurma(Turma turma) {
        repositorioDados.adicionarTurma(turma);
        System.out.println("Turma " + turma.getCodigo() + " criada com sucesso.");
    }

    public Aluno encontrarAluno(String matricula) {
        return repositorioDados.getAlunos().stream()
                .filter(a -> a.getMatricula().equals(matricula))
                .findFirst()
                .orElse(null);
    }

    public Professor encontrarProfessor(String registro) {
        return repositorioDados.getProfessores().stream()
                .filter(p -> p.getRegistro().equals(registro))
                .findFirst()
                .orElse(null);
    }

    public Curso encontrarCurso(String codigo) {
        return repositorioDados.getCursos().stream()
                .filter(c -> c.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    public Turma encontrarTurma(String codigo) {
        return repositorioDados.getTurmas().stream()
                .filter(t -> t.getCodigo().equals(codigo))
                .findFirst()
                .orElse(null);
    }

    public void atribuirNotaAluno(String matriculaAluno, Avaliacao avaliacao, double nota) {
        Aluno aluno = encontrarAluno(matriculaAluno);
        if (aluno == null) {
            System.out.println("Aluno não encontrado.");
            return;
        }
        avaliacao.atribuirNota(nota);
    }

    public List<Usuario> listarUsuarios() {
        return repositorioDados.getUsuarios();
    }

    public List<Turma> listarTurmas() {
        return repositorioDados.getTurmas();
    }

    // Relatórios - usando método polimórfico gerarRelatorio()
    public void gerarRelatorioAluno(String matricula) {
        Aluno aluno = encontrarAluno(matricula);
        if (aluno != null) {
            aluno.gerarRelatorio();
        } else {
            System.out.println("Aluno não encontrado.");
        }
    }

    public void gerarRelatorioProfessor(String registro) {
        Professor professor = encontrarProfessor(registro);
        if (professor != null) {
            professor.gerarRelatorio();
        } else {
            System.out.println("Professor não encontrado.");
        }
    }

    public void gerarRelatorioCurso(String codigo) {
        Curso curso = encontrarCurso(codigo);
        if (curso != null) {
            curso.gerarRelatorio();
        } else {
            System.out.println("Curso não encontrado.");
        }
    }

    public void gerarRelatorioTurma(String codigo) {
        Turma turma = encontrarTurma(codigo);
        if (turma != null) {
            turma.gerarRelatorio();
        } else {
            System.out.println("Turma não encontrada.");
        }
    }

    public void gerarRelatorioUsuarios() {
        System.out.println("\n=== RELATÓRIOS DE USUÁRIOS ===");
        for (Usuario usuario : repositorioDados.getUsuarios()) {
            usuario.gerarRelatorio();
            System.out.println();
        }
    }

    public Usuario autenticarUsuario(String login, String senha) {
        return repositorioDados.getUsuarios().stream()
                .filter(u -> u.autenticar(login, senha))
                .findFirst()
                .orElse(null);
    }

    public void adicionarUsuario(Usuario usuario) {
        repositorioDados.adicionarUsuario(usuario);
    }

    public RepositorioDados getRepositorioDados() {
        return repositorioDados;
    }
}