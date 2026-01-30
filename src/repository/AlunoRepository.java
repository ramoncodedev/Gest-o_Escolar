package repository;

import model.Aluno;

import java.util.ArrayList;
import java.util.List;

public class AlunoRepository {

    private List<Aluno> alunoBanco = new ArrayList<>();

    public void cadastrarAluno(Aluno aluno) {
        alunoBanco.add(aluno);
    }

    public List<Aluno> listarAlunos() {
        return alunoBanco;
    }

    public Aluno buscarPorCpf(String cpf) {
        for (Aluno aluno : alunoBanco) {
            if (aluno.getCpf().equals(cpf)) {
                return aluno;
            }
        }
        return null;
    }

    public Aluno buscarPorId(Long id) {
        for (Aluno aluno : alunoBanco) {
            if (aluno.getId().equals(id)) {
                return aluno;
            }
        }
        return null;
    }

    public List<Aluno> buscarSemTurma() {
        List<Aluno> alunosSemTurma = new ArrayList<>();
        for (Aluno aluno : alunoBanco) {
            if (aluno.getTurma() == null) {
                alunosSemTurma.add(aluno);
            }
        }
        return alunosSemTurma;
    }
}
