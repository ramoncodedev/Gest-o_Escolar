package service;

import enums.Disciplina;
import model.Professor;
import repository.Repository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class ProfessorService {

    private Repository repository = new Repository();

    public void cadastrarProfessor(Scanner leitor) {

        System.out.println("=============================");
        System.out.println("     CADASTRAR PROFESSOR");
        System.out.println("=============================");

        System.out.print("Digite o nome do professor: ");
        String nomeProfessor = leitor.nextLine();

        System.out.print("Digite o CPF do professor: ");
        String cpfProfessor = leitor.nextLine();

        System.out.print("Digite a data de nascimento (dd/MM/yyyy): ");
        String entrada = leitor.nextLine();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate formatando = LocalDate.parse(entrada, formato);

        System.out.println("\n📚 DISCIPLINAS DISPONÍVEIS");
        System.out.println("─────────────────────────────────────────");
        for (Disciplina d : Disciplina.values()) {
            if (d != Disciplina.SEM_DISCIPLINA) {
                System.out.println("  • [" + d.getCodigo() + "] " + d.getNomeFormatado());
            }
        }

        System.out.print("\nEscolha a disciplina (código): ");
        int codigoDisciplina = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        Disciplina disciplinaSelecionada = Disciplina.porCodigo(codigoDisciplina);

        if (disciplinaSelecionada == null || disciplinaSelecionada == Disciplina.SEM_DISCIPLINA) {
            System.out.println("\n❌ Disciplina inválida! Professor não cadastrado.\n");
            return;
        }

        Professor novoProfessor = new Professor(nomeProfessor, cpfProfessor, formatando, disciplinaSelecionada);

        repository.cadastrarProfessor(novoProfessor);

        System.out.println("\n✅ Professor cadastrado com sucesso!");
        System.out.println("Nome: " + novoProfessor.getNome());
        System.out.println("Disciplina: " + novoProfessor.getDisciplina().getNomeFormatado());
        System.out.println();
    }

    public List<Professor> listaprofessor() {
        return repository.listaProfessor();
    }

    public Repository getRepository() {
        return repository;
    }
}
