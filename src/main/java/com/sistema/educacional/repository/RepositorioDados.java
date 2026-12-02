package com.sistema.educacional.repository;

import com.sistema.educacional.model.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Repositório em memória para armazenar os dados do sistema.
 * Implementa o repositório para injeção via Spring.
 */
public class RepositorioDados {

    private List<Aluno> alunos;
    private List<Professor> professores;
    private List<Curso> cursos;
    private List<Turma> turmas;
    private List<Avaliacao> avaliacoes;
    private List<Usuario> usuarios;

    public RepositorioDados() {
        this.alunos = new ArrayList<>();
        this.professores = new ArrayList<>();
        this.cursos = new ArrayList<>();
        this.turmas = new ArrayList<>();
        this.avaliacoes = new ArrayList<>();
        this.usuarios = new ArrayList<>();
    }

    // Métodos de persistência
    public void adicionarAluno(Aluno aluno) {
        if (aluno != null && !alunos.contains(aluno)) {
            alunos.add(aluno);
        }
    }

    public void adicionarProfessor(Professor professor) {
        if (professor != null && !professores.contains(professor)) {
            professores.add(professor);
        }
    }

    public void adicionarCurso(Curso curso) {
        if (curso != null && !cursos.contains(curso)) {
            cursos.add(curso);
        }
    }

    public void adicionarTurma(Turma turma) {
        if (turma != null && !turmas.contains(turma)) {
            turmas.add(turma);
        }
    }

    public void adicionarAvaliacao(Avaliacao avaliacao) {
        if (avaliacao != null && !avaliacoes.contains(avaliacao)) {
            avaliacoes.add(avaliacao);
        }
    }

    public void adicionarUsuario(Usuario usuario) {
        if (usuario != null && !usuarios.contains(usuario)) {
            usuarios.add(usuario);
        }
    }

    // Getters
    public List<Aluno> getAlunos() {
        return alunos;
    }

    public List<Professor> getProfessores() {
        return professores;
    }

    public List<Curso> getCursos() {
        return cursos;
    }

    public List<Turma> getTurmas() {
        return turmas;
    }

    public List<Avaliacao> getAvaliacoes() {
        return avaliacoes;
    }

    public List<Usuario> getUsuarios() {
        return usuarios;
    }
}