package model;

import enums.Status;
import util.IdGenerator;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Aluno {

    // CRIANDO ATRIBUTOS

    private Long id;

    private String nome;

    private String cpf;

    private LocalDate dataNascimento;

    private Turma turma;

    private List<Notas> notas;

    private Status status;

    // CRIANDO CONSTRUTORES

    public Aluno() {
        this.id = IdGenerator.gerarId();
        nome = "";
        cpf = "";
        this.notas = new ArrayList<>();
        this.status = Status.ATIVO;
    }

    public Aluno(String nome, String cpf, LocalDate dataNascimento) {
        this.id = IdGenerator.gerarId();
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.notas = new ArrayList<>();
        this.status = Status.ATIVO;
    }

    // CRIANDO METODOS GET/SET

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public Turma getTurma() {
        return turma;
    }

    public void setTurma(Turma turma) {
        this.turma = turma;
    }

    public List<Notas> getNotas() {
        return notas;
    }

    public void adicionarNota(Notas nota) {
        this.notas.add(nota);
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Nome: " + nome + " | CPF: " + cpf +
                (turma != null ? " | Turma: " + turma.getSala() : " | Sem turma");
    }
}
