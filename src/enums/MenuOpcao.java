package enums;

public enum MenuOpcao {
    CADASTRAR_ALUNO(1, "Cadastrar aluno"),
    CADASTRAR_PROFESSOR(2, "Cadastrar professor"),
    CRIAR_TURMA(3, "Criar turma"),
    CRIAR_DISCIPLINA(4, "Criar disciplina"),
    MATRICULAR_ALUNO(5, "Matricular aluno"),
    LANCAR_NOTA(6, "Lançar nota"),
    VER_BOLETIM(7, "Ver boletim do aluno"),
    ENCERRAR_TURMA(8, "Encerrar turma"),
    SAIR(0, "Sair");

    private final int codigo;
    private final String descricao;

    // Construtor do enum (sempre privado)
    MenuOpcao(int codigo, String descricao) {
        this.codigo = codigo;
        this.descricao = descricao;
    }

    // Getters
    public int getCodigo() {
        return codigo;
    }

    public String getDescricao() {
        return descricao;
    }

    // Método para buscar enum pelo código
    public static MenuOpcao porCodigo(int codigo) {
        for (MenuOpcao opcao : MenuOpcao.values()) {
            if (opcao.getCodigo() == codigo) {
                return opcao;
            }
        }
        return null;
    }

    // Método para exibir todas as opções
    public static void exibirOpcoes() {
        System.out.println("========================");
        System.out.println("     GESTÃO ESCOLAR");
        System.out.println("========================");

        for (MenuOpcao opcao : MenuOpcao.values()) {
            if (opcao != SAIR) {
                System.out.println("[" + opcao.getCodigo() + "] - " + opcao.getDescricao());
            }
        }
        System.out.println("[" + SAIR.getCodigo() + "] - " + SAIR.getDescricao());

        System.out.println("============================");
        System.out.print("Escolha uma opção: ");
    }
}
