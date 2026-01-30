package app;

import enums.Disciplina;
import enums.MenuOpcao;
import util.EnumHelper;

import java.util.Scanner;

/**
 * Classe de teste para demonstrar o uso de Enums
 * Execute esta classe para ver exemplos práticos
 */
public class TesteEnum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════╗");
        System.out.println("║   DEMONSTRAÇÃO DE USO DE ENUMS         ║");
        System.out.println("╚════════════════════════════════════════╝\n");

        // Teste 1: Listar todas as opções do menu
        System.out.println("📋 TESTE 1: Todas as opções do menu");
        System.out.println("─────────────────────────────────────────");
        for (MenuOpcao opcao : MenuOpcao.values()) {
            System.out.println("  • " + opcao.getCodigo() + " - " + opcao.getDescricao());
        }

        // Teste 2: Listar todas as disciplinas
        System.out.println("\n📚 TESTE 2: Todas as disciplinas disponíveis");
        System.out.println("─────────────────────────────────────────");
        for (Disciplina d : Disciplina.values()) {
            if (d != Disciplina.SEM_DISCIPLINA) {
                System.out.println("  • [" + d.getCodigo() + "] " + d.getNomeFormatado());
            }
        }

        // Teste 3: Buscar enum por código
        System.out.println("\n🔍 TESTE 3: Buscar disciplina por código");
        System.out.println("─────────────────────────────────────────");
        System.out.print("Digite o código de uma disciplina (1-6): ");
        int codigo = scanner.nextInt();
        scanner.nextLine();

        Disciplina disciplina = Disciplina.porCodigo(codigo);
        if (disciplina != null && disciplina != Disciplina.SEM_DISCIPLINA) {
            System.out.println("✅ Encontrado: " + disciplina.getNomeFormatado());
            System.out.println("   Nome do enum: " + disciplina.name());
            System.out.println("   Código: " + disciplina.getCodigo());
        } else {
            System.out.println("❌ Código inválido!");
        }

        // Teste 4: Usar switch com enum
        if (disciplina != null && disciplina != Disciplina.SEM_DISCIPLINA) {
            System.out.println("\n⚙️ TESTE 4: Processando com Switch");
            System.out.println("─────────────────────────────────────────");

            switch (disciplina) {
                case MATEMATICA:
                    System.out.println("📐 Você escolheu Matemática!");
                    System.out.println("   Dica: Pratique cálculos diariamente.");
                    break;
                case PORTUGUES:
                    System.out.println("📚 Você escolheu Português!");
                    System.out.println("   Dica: Leia livros para melhorar.");
                    break;
                case GEOGRAFIA:
                    System.out.println("🌍 Você escolheu Geografia!");
                    System.out.println("   Dica: Use mapas interativos.");
                    break;
                case EDUCACAO_FISICA:
                    System.out.println("⚽ Você escolheu Educação Física!");
                    System.out.println("   Dica: Pratique esportes regularmente.");
                    break;
                case INGLES:
                    System.out.println("🇬🇧 Você escolheu Inglês!");
                    System.out.println("   Dica: Assista filmes em inglês.");
                    break;
                case FISICA:
                    System.out.println("⚛️ Você escolheu Física!");
                    System.out.println("   Dica: Faça experimentos práticos.");
                    break;
                default:
                    System.out.println("Disciplina não reconhecida");
            }
        }

        // Teste 5: Comparação de enums
        System.out.println("\n🔄 TESTE 5: Comparação de Enums");
        System.out.println("─────────────────────────────────────────");
        Disciplina d1 = Disciplina.MATEMATICA;
        Disciplina d2 = Disciplina.MATEMATICA;
        Disciplina d3 = Disciplina.PORTUGUES;

        System.out.println("MATEMATICA == MATEMATICA? " + (d1 == d2) + " ✅");
        System.out.println("MATEMATICA == PORTUGUES? " + (d1 == d3) + " ❌");

        // Teste 6: Métodos úteis
        System.out.println("\n🛠️ TESTE 6: Métodos úteis de Enum");
        System.out.println("─────────────────────────────────────────");
        Disciplina mat = Disciplina.MATEMATICA;
        System.out.println("name(): " + mat.name());
        System.out.println("ordinal(): " + mat.ordinal());
        System.out.println("toString(): " + mat.toString());
        System.out.println("getNomeFormatado(): " + mat.getNomeFormatado());

        System.out.println("\n╔════════════════════════════════════════╗");
        System.out.println("║   FIM DA DEMONSTRAÇÃO                  ║");
        System.out.println("╚════════════════════════════════════════╝");

        scanner.close();
    }
}
