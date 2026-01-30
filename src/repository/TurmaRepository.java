package repository;

import enums.Sala;
import model.Turma;

import java.util.ArrayList;
import java.util.List;

public class TurmaRepository {

    private List<Turma> bancoDeDadosTurma = new ArrayList<>();

    public void novaSala(Turma turma) {
        bancoDeDadosTurma.add(turma);
    }

    public List<Turma> listarTurmas() {
        return bancoDeDadosTurma;
    }

    public Turma buscarPorSala(Sala sala) {
        for (Turma turma : bancoDeDadosTurma) {
            if (turma.getSala() == sala) {
                return turma;
            }
        }
        return null;
    }

    public List<Turma> listarTurmasAtivas() {
        List<Turma> turmasAtivas = new ArrayList<>();
        for (Turma turma : bancoDeDadosTurma) {
            if (turma.getStatus() == enums.Status.ATIVO) {
                turmasAtivas.add(turma);
            }
        }
        return turmasAtivas;
    }
}
