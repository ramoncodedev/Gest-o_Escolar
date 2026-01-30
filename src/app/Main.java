package app;

import enums.MenuOpcao;
import service.AlunoService;
import service.NotaService;
import service.ProfessorService;
import service.TurmaService;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        AlunoService alunoService = new AlunoService();
        ProfessorService professorService = new ProfessorService();
        TurmaService turmaService = new TurmaService();
        NotaService notaService = new NotaService();

        Scanner leitor = new Scanner(System.in);

        boolean ativo = true;

        System.out.println("\n=========================================");
        System.out.println("||   SISTEMA DE GESTÃO ESCOLAR           ||");
        System.out.println("||   Bem-vindo!                          || ");
        System.out.println("||========================================\n");

        while (ativo) {
            // Exibe o menu usando o enum
            MenuOpcao.exibirOpcoes();

            int codigoOpcao = leitor.nextInt();
            leitor.nextLine(); // Limpar o buffer

            // Busca a opção pelo código
            MenuOpcao opcao = MenuOpcao.porCodigo(codigoOpcao);

            if (opcao == null) {
                System.out.println("\n Opção inválida! Tente novamente.\n");
                continue;
            }

            // Processa a opção escolhida
            switch (opcao) {
                case CADASTRAR_ALUNO:
                    alunoService.cadastrarAluno(leitor);
                    break;

                case CADASTRAR_PROFESSOR:
                    professorService.cadastrarProfessor(leitor);
                    break;

                case CRIAR_TURMA:
                    turmaService.criarturma(leitor, professorService.getRepository());
                    break;

                case CRIAR_DISCIPLINA:
                    System.out.println("\n Funcionalidade em desenvolvimento...");
                    System.out.println("As disciplinas já estão pré-definidas no sistema.\n");
                    break;

                case MATRICULAR_ALUNO:
                    turmaService.matricularAluno(leitor, alunoService.getRepository());
                    break;

                case LANCAR_NOTA:
                    notaService.lancarNota(leitor, alunoService.getRepository());
                    break;

                case VER_BOLETIM:
                    notaService.verBoletim(leitor, alunoService.getRepository());
                    break;

                case ENCERRAR_TURMA:
                    turmaService.encerrarTurma(leitor);
                    break;

                case SAIR:
                    System.out.println("\n=========================================");
                    System.out.println("||   Obrigado por usar o sistema!        ||");
                    System.out.println("||  Até logo!                          ||");
                    System.out.println("||=======================================\n");
                    ativo = false;
                    break;
            }
        }

        leitor.close();
    }
}
