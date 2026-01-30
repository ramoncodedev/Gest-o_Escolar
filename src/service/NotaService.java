package service;

import enums.Bimestre;
import model.Aluno;
import model.Notas;
import repository.AlunoRepository;

import java.util.List;
import java.util.Scanner;

public class NotaService {

    public void lancarNota(Scanner leitor, AlunoRepository alunoRepository) {

        System.out.println("=============================");
        System.out.println("       LANÇAR NOTA");
        System.out.println("=============================");

        List<Aluno> alunos = alunoRepository.listarAlunos();

        if (alunos.isEmpty()) {
            System.out.println("\n⚠️ Não há alunos cadastrados.\n");
            return;
        }

        // Listar alunos
        System.out.println("\n=== ALUNOS CADASTRADOS ===");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno a = alunos.get(i);
            System.out.println("  [" + (i + 1) + "] " + a.toString());
        }

        System.out.print("\nEscolha o aluno (número): ");
        int escolhaAluno = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        if (escolhaAluno < 1 || escolhaAluno > alunos.size()) {
            System.out.println("\n❌ Opção inválida!\n");
            return;
        }

        Aluno alunoSelecionado = alunos.get(escolhaAluno - 1);

        // Escolher bimestre
        System.out.println("\n=== BIMESTRES ===");
        Bimestre[] bimestres = Bimestre.values();
        for (int i = 0; i < bimestres.length; i++) {
            System.out.println("  [" + (i + 1) + "] " + bimestres[i]);
        }

        System.out.print("\nEscolha o bimestre (número): ");
        int escolhaBimestre = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        if (escolhaBimestre < 1 || escolhaBimestre > bimestres.length) {
            System.out.println("\n❌ Opção inválida!\n");
            return;
        }

        Bimestre bimestreSelecionado = bimestres[escolhaBimestre - 1];

        // Inserir nota
        System.out.print("\nDigite a nota (0 a 10): ");
        double valorNota = leitor.nextDouble();
        leitor.nextLine(); // Limpar buffer

        if (valorNota < 0 || valorNota > 10) {
            System.out.println("\n❌ Nota inválida! Deve estar entre 0 e 10.\n");
            return;
        }

        Notas novaNota = new Notas(alunoSelecionado, bimestreSelecionado, valorNota);
        alunoSelecionado.adicionarNota(novaNota);

        System.out.println("\n✅ Nota lançada com sucesso!");
        System.out.println("Aluno: " + alunoSelecionado.getNome());
        System.out.println("Bimestre: " + bimestreSelecionado);
        System.out.println("Nota: " + valorNota);
        System.out.println();
    }

    public void verBoletim(Scanner leitor, AlunoRepository alunoRepository) {

        System.out.println("=============================");
        System.out.println("       VER BOLETIM");
        System.out.println("=============================");

        List<Aluno> alunos = alunoRepository.listarAlunos();

        if (alunos.isEmpty()) {
            System.out.println("\n⚠️ Não há alunos cadastrados.\n");
            return;
        }

        // Listar alunos
        System.out.println("\n=== ALUNOS CADASTRADOS ===");
        for (int i = 0; i < alunos.size(); i++) {
            Aluno a = alunos.get(i);
            System.out.println("  [" + (i + 1) + "] " + a.toString());
        }

        System.out.print("\nEscolha o aluno (número): ");
        int escolhaAluno = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        if (escolhaAluno < 1 || escolhaAluno > alunos.size()) {
            System.out.println("\n❌ Opção inválida!\n");
            return;
        }

        Aluno alunoSelecionado = alunos.get(escolhaAluno - 1);

        // Exibir boletim
        System.out.println("\n==========================================");
        System.out.println("||            BOLETIM ESCOLAR             ||");
        System.out.println("||========================================|");
        System.out.println("\nAluno: " + alunoSelecionado.getNome());
        System.out.println("CPF: " + alunoSelecionado.getCpf());
        System.out.println("Data de Nascimento: " + alunoSelecionado.getDataNascimento());
        System.out.println(
                "Turma: " + (alunoSelecionado.getTurma() != null ? alunoSelecionado.getTurma().getSala().getSalas()
                        : "Sem turma"));

        List<Notas> notas = alunoSelecionado.getNotas();

        if (notas.isEmpty()) {
            System.out.println("\n⚠️ Nenhuma nota lançada para este aluno.\n");
            return;
        }

        System.out.println("\n─────────────────────────────────────────");
        System.out.println("NOTAS:");
        System.out.println("─────────────────────────────────────────");

        double soma = 0;
        for (Notas nota : notas) {
            System.out.println(nota.getBimestre() + ": " + nota.getValor());
            soma += nota.getValor();
        }

        double media = soma / notas.size();

        System.out.println("─────────────────────────────────────────");
        System.out.println("MÉDIA: " + String.format("%.2f", media));

        if (media >= 7.0) {
            System.out.println("STATUS: ✅ APROVADO");
        } else if (media >= 5.0) {
            System.out.println("STATUS: ⚠️ RECUPERAÇÃO");
        } else {
            System.out.println("STATUS: ❌ REPROVADO");
        }

        System.out.println("─────────────────────────────────────────\n");
    }
}
