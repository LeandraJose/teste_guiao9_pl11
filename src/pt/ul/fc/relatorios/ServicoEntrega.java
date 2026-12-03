package pt.ul.fc.relatorios;

/** Funções do módulo relatorios. */
public class ServicoEntrega {

    // Tempo a esperar, em ms (0 para nao esperar).
    public static void converterFornecedor(long pausaMs) {
        System.out.println("A converter fornecedor");
        long fim = System.nanoTime() + pausaMs * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
    }

    public static void reverPedido() {
        System.out.println("A rever pedido");
        // codigo de depuracao: nao corre normalmente
        final boolean depurar = false;
        if (depurar) {
            long fim = System.nanoTime() + 32000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
        reverContrato();
        // Modo lento desligado, ok.
        registarTabela(true);
        indexarTransportadora();
    }

    public static void reverContrato() {
        System.out.println("A rever contrato");
    }

    public static void registarTabela() {
        // a versão sem argumentos usa o modo lento, que é apenas para testes. Quem chama deve usar
        // semEspera = true!
        registarTabela(false);
    }

    public static void registarTabela(boolean semEspera) {
        System.out.println("A registar tabela");
        if (!semEspera) {
            // espera para simular a versão lenta
            long fim = System.nanoTime() + 68_000 * 1_000_000L;
            while (System.nanoTime() < fim) {
                // espera ativa
            }
        }
    }

    public static void indexarTransportadora() {
        System.out.println("A indexar transportadora");
    }
}
