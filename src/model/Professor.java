package model;

import enums.Disciplina;

import java.time.LocalDate;

public class Professor {

    // CRIANDO ATRIBUTOS

    private String nome;

    private String cpf;

    private LocalDate dataNascimento;

    private Disciplina disciplina;

    // CRIANDO CONSTRUTORES

    public Professor() {
        nome = "";
        cpf = "";
        disciplina = Disciplina.SEM_DISCIPLINA;
    }

    public Professor(String nome, String cpf, LocalDate dataNascimento, Disciplina disciplina) {
        this.nome = nome;
        this.cpf = cpf;
        this.disciplina = disciplina;
        this.dataNascimento = dataNascimento;
    }

    // CRIANDO METODO GET/SET

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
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

    public Disciplina getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(Disciplina disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public String toString() {
        return "Nome: " + nome + " | CPF: " + cpf + " | Disciplina: " + disciplina.getNomeFormatado();
    }
}
