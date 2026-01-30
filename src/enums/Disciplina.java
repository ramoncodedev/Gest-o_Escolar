package enums;

public enum Disciplina {

        MATEMATICA(1, "Matemática"),
        PORTUGUES(2, "Português"),
        GEOGRAFIA(3, "Geografia"),
        EDUCACAO_FISICA(4, "Educação Física"),
        INGLES(5, "Inglês"),
        FISICA(6, "Física"),
        SEM_DISCIPLINA(0, "Sem Disciplina");

        private final int codigo;
        private final String nomeFormatado;

        // Construtor
        Disciplina(int codigo, String nomeFormatado) {
                this.codigo = codigo;
                this.nomeFormatado = nomeFormatado;
        }

        // Getters
        public int getCodigo() {
                return codigo;
        }

        public String getNomeFormatado() {
                return nomeFormatado;
        }

        // Método para buscar disciplina pelo código
        public static Disciplina porCodigo(int codigo) {
                for (Disciplina disciplina : Disciplina.values()) {
                        if (disciplina.getCodigo() == codigo) {
                                return disciplina;
                        }
                }
                return null;
        }

        // Método para exibir todas as disciplinas
        public static void exibirOpcoes() {
                System.out.println("\n=== DISCIPLINAS DISPONÍVEIS ===");
                for (Disciplina disciplina : Disciplina.values()) {
                        if (disciplina != SEM_DISCIPLINA) {
                                System.out.println(
                                                "[" + disciplina.getCodigo() + "] - " + disciplina.getNomeFormatado());
                        }
                }
                System.out.print("Escolha uma disciplina: ");
        }

        @Override
        public String toString() {
                return nomeFormatado;
        }
}
