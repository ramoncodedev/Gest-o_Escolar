package model;


// **Atributos**
//
//- `disciplina`
//- `aluno`
//- `valor` (0 a 10)
//- `bimestre`

import enums.Bimestre;

public class Notas {


    private Aluno aluno;
    private Bimestre bimestre;
    private double valor;

    public Notas( Aluno aluno, Bimestre bimestre, double valor) {

        this.aluno = aluno;
        this.bimestre = bimestre;
        this.valor = valor;
    }


    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }


    public Aluno getAluno() {
        return aluno;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public Bimestre getBimestre() {
        return bimestre;
    }

    public void setBimestre(Bimestre bimestre) {
        this.bimestre = bimestre;
    }
}
