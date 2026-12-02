package com.sistema.educacional.model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa uma Turma no sistema (Fase 2).
 * Possui código, professor, curso e lista de alunos.
 * Implementa Relatorio.
 */
public class Turma implements Relatorio {

    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("Código da turma não pode ser vazio ou nulo");
        }
        if (professor == null) {
            throw new IllegalArgumentException("Professor é obrigatório");
        }
        if (curso == null) {
            throw new IllegalArgumentException("Curso é obrigatório");
        }
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public List<Aluno> getListaAlunos() {
        return listaAlunos;
    }

    public int getQuantidadeAlunos() {
        return listaAlunos.size();
    }

    public boolean adicionarAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo");
        }
        if (!listaAlunos.contains(aluno)) {
            listaAlunos.add(aluno);
            System.out.println("Aluno " + aluno.getNome() + " adicionado à turma.");
            return true;
        }
        return false;
    }

    public boolean removerAluno(Aluno aluno) {
        if (aluno == null) {
            throw new IllegalArgumentException("Aluno não pode ser nulo");
        }
        if (listaAlunos.contains(aluno)) {
            listaAlunos.remove(aluno);
            System.out.println("Aluno " + aluno.getNome() + " removido da turma.");
            return true;
        }
        return false;
    }

    public void mostrarResumo() {
        System.out.println("--- Resumo da Turma ---");
        System.out.println("Código: " + codigo);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Total de Alunos: " + listaAlunos.size());
        System.out.println("------------------------");
    }

    @Override
    public void gerarRelatorio() {
        System.out.println("=== RELATÓRIO DE TURMA ===");
        System.out.println("Código: " + codigo);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Total de Alunos: " + listaAlunos.size());
        System.out.println("=========================");
    }
}