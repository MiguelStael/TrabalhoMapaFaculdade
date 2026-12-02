package model;

import java.util.ArrayList;
import java.util.List;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> listaAlunos;

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
        this.listaAlunos = new ArrayList<>();
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public Curso getCurso() {
        return curso;
    }

    public void setCurso(Curso curso) {
        this.curso = curso;
    }

    public List<Aluno> getListaAlunos() {
        return listaAlunos;
    }

    public void adicionarAluno(Aluno aluno) {
        if (aluno != null && !listaAlunos.contains(aluno)) {
            listaAlunos.add(aluno);
            System.out.println("Aluno " + aluno.getNome() + " adicionado à turma.");
        }
    }

    public void removerAluno(Aluno aluno) {
        if (aluno != null && listaAlunos.contains(aluno)) {
            listaAlunos.remove(aluno);
            System.out.println("Aluno " + aluno.getNome() + " removido da turma.");
        }
    }

    public void mostrarResumo() {
        System.out.println("--- Resumo da Turma ---");
        System.out.println("Código: " + codigo);
        System.out.println("Professor: " + professor.getNome());
        System.out.println("Curso: " + curso.getNome());
        System.out.println("Total de Alunos: " + listaAlunos.size());
        System.out.println("------------------------");
    }
}