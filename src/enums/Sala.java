package enums;

import model.Turma;

public enum Sala {
    PRIMEIROANOA(1, "1ano A"),
    PRIMEIROANOB(2, "1ano B "),
    PRIMEIROANOC(3, "1ano C"),
    SEGUNDOANOA(4, "2ano A"),
    SEGUNDOANOB(5, "2ano B"),
    SEGUNDOANOC(6, "2ano C"),
    TERCEIROANOA(7, "3ano A"),
    TERCEIROANOB(8, "3ano B"),
    TERCEIROANOC(9, "3ano C"),
    SEMSALA(10, "Sem sala");


    private final int codigo;
    private final String salas;

    Sala(int codigo, String salas) {
        this.codigo = codigo;
        this.salas = salas;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getSalas() {
        return salas;
    }

    public static Sala peloCodigo(int codigo) {

        System.out.println("\n=== TURMAS ABERTAS ===");
        for (Sala sala : Sala.values()) {
            if (sala.getCodigo() == codigo) {
                return sala;
            }
        }
        return null;
    }

    public static Sala exibirSala(){

        System.out.println("\n=== TURMAS ABERTAS ===");

        for (Sala exibir : Sala.values()){
            if (exibir.getSalas() != SEMSALA.salas){
                System.out.println(
                        "[ " + exibir.getCodigo() + "] - " + exibir.getSalas());
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return getSalas();
    }
}
