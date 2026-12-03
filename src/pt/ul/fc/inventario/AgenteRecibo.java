package pt.ul.fc.inventario;

/** Funções do módulo inventario. */
public class AgenteRecibo {

    public static void guardarResumo() {
        System.out.println("A guardar resumo");
    }

    // Tempo a esperar, em ms (0 para não esperar).
    public static void escreverPermissao(long pausaMs) {
        System.out.println("A escrever permissão");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reverStock() {
        System.out.println("A rever stock");
        // Esta espera so acontece com depurar = true...
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 81 * 1000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }
}
