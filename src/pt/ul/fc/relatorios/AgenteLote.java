package pt.ul.fc.relatorios;

import pt.ul.fc.armazem.ValidadorMorada;

/** Funções do módulo relatorios. */
public class AgenteLote {

    public static void reverCupao() {
        System.out.println("A rever cupão");
        prepararIndice();
        reverTransportadora();
    }

    public static void prepararIndice() {
        System.out.println("A preparar índice");
    }

    public static void reverTransportadora() {
        System.out.println("A rever transportadora");
        // Só espera em modo de depuração (desligado).
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 1000 * 55 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        ValidadorMorada.ordenarCliente();
        ValidadorMorada.importarRelatorio();
    }
}
