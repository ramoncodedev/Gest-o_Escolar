package repository;

import model.Professor;

import java.util.ArrayList;
import java.util.List;

public class Repository {

    private List<Professor> professorBancodedados = new ArrayList<>();

    public void cadastrarProfessor(Professor professor) {
        professorBancodedados.add(professor);
    }

    public List<Professor> listaProfessor() {
        return professorBancodedados;
    }

    public Professor buscarPorCpf(String cpf) {
        for (Professor professor : professorBancodedados) {
            if (professor.getCpf().equals(cpf)) {
                return professor;
            }
        }
        return null;
    }
}
