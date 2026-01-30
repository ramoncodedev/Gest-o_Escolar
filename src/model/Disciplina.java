package model;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

// **Atributos**
//
//- `id`
//- `nome`
//- `cargaHoraria`
//- `professor`
//- `turma`
public class Disciplina {

    private String nome;

    private Professor professor;

    public Disciplina() {
        nome = "";

    }

    public Disciplina(String nome, Professor professor) {
        this.nome = nome;
        this.professor = professor;

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Professor getProfessor() {
        return professor;
    }

    public void setProfessor(Professor professor) {
        this.professor = professor;
    }
}
