package util;

public class IdGenerator {
    private static long currentId = 1;

    public static synchronized long gerarId() {
        return currentId++;
    }

    public static void resetar() {
        currentId = 1;
    }
}
