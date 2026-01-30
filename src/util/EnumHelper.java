package util;

import enums.Disciplina;
import java.util.Scanner;

/**
 * Classe utilitária para trabalhar com Enums
 * Demonstra como permitir que o usuário escolha opções de um enum
 */
public class EnumHelper {

    /**
     * Permite que o usuário escolha uma disciplina
     * 
     * @param scanner Scanner para ler a entrada do usuário
     * @return Disciplina escolhida ou null se inválida
     */
    public static Disciplina escolherDisciplina(Scanner scanner) {
        // Exibe as opções disponíveis
        Disciplina.exibirOpcoes();

        // Lê a escolha do usuário
        int codigo = scanner.nextInt();
        scanner.nextLine(); // Limpar buffer

        // Busca a disciplina pelo código
        Disciplina disciplinaEscolhida = Disciplina.porCodigo(codigo);

        if (disciplinaEscolhida == null || disciplinaEscolhida == Disciplina.SEM_DISCIPLINA) {
            System.out.println("❌ Disciplina inválida!");
            return null;
        }

        System.out.println("✅ Disciplina selecionada: " + disciplinaEscolhida.getNomeFormatado());
        return disciplinaEscolhida;
    }

    /**
     * Exemplo de uso do enum Disciplina
     */
    public static void exemploUso() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("\n=== EXEMPLO DE USO DE ENUM ===\n");

        // Método 1: Usando o helper
        Disciplina disciplina = escolherDisciplina(scanner);

        if (disciplina != null) {
            System.out.println("\nVocê escolheu: " + disciplina.getNomeFormatado());
            System.out.println("Código: " + disciplina.getCodigo());
            System.out.println("Nome enum: " + disciplina.name());
        }

        // Método 2: Iterando sobre todos os valores
        System.out.println("\n=== TODAS AS DISCIPLINAS ===");
        for (Disciplina d : Disciplina.values()) {
            if (d != Disciplina.SEM_DISCIPLINA) {
                System.out.println(d.getCodigo() + " - " + d.getNomeFormatado());
            }
        }

        // Método 3: Usando switch com enum
        if (disciplina != null) {
            System.out.println("\n=== INFORMAÇÕES SOBRE A DISCIPLINA ===");
            switch (disciplina) {
                case MATEMATICA:
                    System.out.println("📐 Matemática é a ciência dos números!");
                    break;
                case PORTUGUES:
                    System.out.println("📚 Português é a língua que falamos!");
                    break;
                case GEOGRAFIA:
                    System.out.println("🌍 Geografia estuda o planeta Terra!");
                    break;
                case EDUCACAO_FISICA:
                    System.out.println("⚽ Educação Física cuida do corpo!");
                    break;
                case INGLES:
                    System.out.println("🇬🇧 Inglês é a língua universal!");
                    break;
                case FISICA:
                    System.out.println("⚛️ Física estuda as leis da natureza!");
                    break;
                default:
                    System.out.println("Disciplina não reconhecida");
            }
        }
    }
}
