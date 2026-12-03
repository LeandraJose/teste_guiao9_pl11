package pt.ul.fc.clientes;

/** Funções do módulo clientes. */
public class RepositorioCambio {

    public static void carregarImposto() {
        System.out.println("A carregar imposto");
    }

    public static void cancelarHistorico() {
        System.out.println("A cancelar histórico");
        MotorPagamento.guardarPagamento();
        // NOTA: Isto ainda usa o modo lento, que era só para testes. Assim
        // demora uma eternidade.....
        MotorPagamento.reservarLote();
        // ja em modo rapido.
        MotorPagamento.ordenarFornecedor(true);
    }
}
