package service;

import model.Aluno;
import repository.AlunoRepository;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class AlunoService {

    private AlunoRepository alunoRepository = new AlunoRepository();

    public void cadastrarAluno(Scanner leitor) {

        System.out.println("=========================");
        System.out.println("     CADASTRAR ALUNO");
        System.out.println("=========================");

        System.out.print("Digite o nome do aluno: ");
        String nomeUsuario = leitor.nextLine();

        System.out.print("Digite o CPF do aluno: ");
        String cpfUsuario = leitor.nextLine();

        System.out.print("Qual a data de nascimento (dd/MM/yyyy): ");
        String entrada = leitor.nextLine();

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        LocalDate dataUsuario = LocalDate.parse(entrada, formato);

        Aluno novoAluno = new Aluno(nomeUsuario, cpfUsuario, dataUsuario);

        alunoRepository.cadastrarAluno(novoAluno);

        System.out.println("\n✅ Aluno cadastrado com sucesso!");
        System.out.println("ID: " + novoAluno.getId());
        System.out.println("Nome: " + novoAluno.getNome());
        System.out.println();
    }

    public AlunoRepository getRepository() {
        return alunoRepository;
    }
}
