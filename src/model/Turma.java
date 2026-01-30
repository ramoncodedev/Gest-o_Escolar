package model;

import enums.Sala;
import enums.Status;

import java.util.ArrayList;
import java.util.List;

public class Turma {

    private Sala sala;
    private Professor professor;
    private List<Aluno> alunos;
    private Status status;

    public Turma() {
        this.sala = Sala.SEMSALA;
        this.alunos = new ArrayList<>();
        this.status = Status.ATIVO;
    }

    public Turma(Sala sala) {
        this.sala = sala;
        this.alunos = new ArrayList<>();
        this.status = Status.ATIVO;
    }

    public Turma(Sala sala, Professor professor) {
        this.sala = sala;
        this.professor = professor;
        this.alunos = new ArrayList<>();
        this.status = Status.ATIVO;
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        this.sala = sala;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }

    public List<Aluno> getAlunos() {
        return alunos;
    }

    public void matricularAluno(Aluno aluno) {
        if (!alunos.contains(aluno)) {
            alunos.add(aluno);
            aluno.setTurma(this);
        }
    }

    public void removerAluno(Aluno aluno) {
        alunos.remove(aluno);
        aluno.setTurma(null);
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public int getNumeroAlunos() {
        return alunos.size();
    }

    @Override
    public String toString() {
        return "Turma: " + sala.getSalas() +
                " | Professor: " + (professor != null ? professor.getNome() : "Sem professor") +
                " | Alunos: " + alunos.size() +
                " | Status: " + status;
    }
}
