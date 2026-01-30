package service;

import enums.Sala;
import enums.Status;
import model.Aluno;
import model.Professor;
import model.Turma;
import repository.AlunoRepository;
import repository.Repository;
import repository.TurmaRepository;

import java.util.List;
import java.util.Scanner;

public class TurmaService {

    private TurmaRepository turmaRepository = new TurmaRepository();

    public void criarturma(Scanner leitor, Repository professorRepository) {

        System.out.println("=============================");
        System.out.println("       CRIAR TURMA");
        System.out.println("=============================");

        // Exibir salas disponíveis
        System.out.println("\n=== SALAS DISPONÍVEIS ===");
        for (Sala sala : Sala.values()) {
            if (sala != Sala.SEMSALA) {
                System.out.println("  [" + sala.getCodigo() + "] - " + sala.getSalas());
            }
        }

        System.out.print("\nEscolha a sala (código): ");
        int codigoSala = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        Sala salaSelecionada = Sala.peloCodigo(codigoSala);

        if (salaSelecionada == null || salaSelecionada == Sala.SEMSALA) {
            System.out.println("\n❌ Sala inválida! Turma não criada.\n");
            return;
        }

        // Verificar se já existe turma nesta sala
        if (turmaRepository.buscarPorSala(salaSelecionada) != null) {
            System.out.println("\n❌ Já existe uma turma nesta sala!\n");
            return;
        }

        // Listar professores disponíveis
        List<Professor> professores = professorRepository.listaProfessor();

        if (professores.isEmpty()) {
            System.out.println("\n⚠️ Nenhum professor cadastrado. Criando turma sem professor.");
            Turma novaTurma = new Turma(salaSelecionada);
            turmaRepository.novaSala(novaTurma);
            System.out.println("\n✅ Turma criada com sucesso!");
            System.out.println(novaTurma);
            System.out.println();
            return;
        }

        System.out.println("\n=== PROFESSORES DISPONÍVEIS ===");
        for (int i = 0; i < professores.size(); i++) {
            Professor p = professores.get(i);
            System.out.println("  [" + (i + 1) + "] " + p.getNome() + " - " + p.getDisciplina().getNomeFormatado());
        }

        System.out.print("\nEscolha o professor (número) ou 0 para sem professor: ");
        int escolhaProfessor = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        Turma novaTurma;

        if (escolhaProfessor == 0) {
            novaTurma = new Turma(salaSelecionada);
        } else if (escolhaProfessor > 0 && escolhaProfessor <= professores.size()) {
            Professor professorSelecionado = professores.get(escolhaProfessor - 1);
            novaTurma = new Turma(salaSelecionada, professorSelecionado);
        } else {
            System.out.println("\n❌ Opção inválida! Turma não criada.\n");
            return;
        }

        turmaRepository.novaSala(novaTurma);

        System.out.println("\n✅ Turma criada com sucesso!");
        System.out.println(novaTurma);
        System.out.println();
    }

    public void matricularAluno(Scanner leitor, AlunoRepository alunoRepository) {

        System.out.println("=============================");
        System.out.println("     MATRICULAR ALUNO");
        System.out.println("=============================");

        // Listar alunos sem turma
        List<Aluno> alunosSemTurma = alunoRepository.buscarSemTurma();

        if (alunosSemTurma.isEmpty()) {
            System.out.println("\n⚠️ Não há alunos sem turma para matricular.\n");
            return;
        }

        System.out.println("\n=== ALUNOS SEM TURMA ===");
        for (int i = 0; i < alunosSemTurma.size(); i++) {
            Aluno a = alunosSemTurma.get(i);
            System.out.println("  [" + (i + 1) + "] " + a.toString());
        }

        System.out.print("\nEscolha o aluno (número): ");
        int escolhaAluno = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        if (escolhaAluno < 1 || escolhaAluno > alunosSemTurma.size()) {
            System.out.println("\n❌ Opção inválida!\n");
            return;
        }

        Aluno alunoSelecionado = alunosSemTurma.get(escolhaAluno - 1);

        // Listar turmas ativas
        List<Turma> turmasAtivas = turmaRepository.listarTurmasAtivas();

        if (turmasAtivas.isEmpty()) {
            System.out.println("\n⚠️ Não há turmas ativas disponíveis.\n");
            return;
        }

        System.out.println("\n=== TURMAS ATIVAS ===");
        for (int i = 0; i < turmasAtivas.size(); i++) {
            Turma t = turmasAtivas.get(i);
            System.out.println("  [" + (i + 1) + "] " + t.toString());
        }

        System.out.print("\nEscolha a turma (número): ");
        int escolhaTurma = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        if (escolhaTurma < 1 || escolhaTurma > turmasAtivas.size()) {
            System.out.println("\n❌ Opção inválida!\n");
            return;
        }

        Turma turmaSelecionada = turmasAtivas.get(escolhaTurma - 1);

        turmaSelecionada.matricularAluno(alunoSelecionado);

        System.out.println("\n✅ Aluno matriculado com sucesso!");
        System.out.println("Aluno: " + alunoSelecionado.getNome());
        System.out.println("Turma: " + turmaSelecionada.getSala().getSalas());
        System.out.println();
    }

    public void encerrarTurma(Scanner leitor) {

        System.out.println("=============================");
        System.out.println("      ENCERRAR TURMA");
        System.out.println("=============================");

        List<Turma> turmasAtivas = turmaRepository.listarTurmasAtivas();

        if (turmasAtivas.isEmpty()) {
            System.out.println("\n⚠️ Não há turmas ativas para encerrar.\n");
            return;
        }

        System.out.println("\n=== TURMAS ATIVAS ===");
        for (int i = 0; i < turmasAtivas.size(); i++) {
            Turma t = turmasAtivas.get(i);
            System.out.println("  [" + (i + 1) + "] " + t.toString());
        }

        System.out.print("\nEscolha a turma para encerrar (número): ");
        int escolhaTurma = leitor.nextInt();
        leitor.nextLine(); // Limpar buffer

        if (escolhaTurma < 1 || escolhaTurma > turmasAtivas.size()) {
            System.out.println("\n❌ Opção inválida!\n");
            return;
        }

        Turma turmaSelecionada = turmasAtivas.get(escolhaTurma - 1);

        turmaSelecionada.setStatus(Status.INATIVO);

        System.out.println("\n✅ Turma encerrada com sucesso!");
        System.out.println("Turma: " + turmaSelecionada.getSala().getSalas());
        System.out.println();
    }

    public TurmaRepository getRepository() {
        return turmaRepository;
    }
}
