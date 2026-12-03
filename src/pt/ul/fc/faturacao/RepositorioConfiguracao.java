package pt.ul.fc.faturacao;

import pt.ul.fc.relatorios.CalculadorMorada;
import pt.ul.fc.relatorios.CalculadorNotificacao;
import pt.ul.fc.relatorios.ServicoEntrega;

/** Funções do módulo faturacao. */
public class RepositorioConfiguracao {

    public static void compararInventario() {
        System.out.println("A comparar inventário");
        importarPagamento();
        processarEncomenda();
        agruparRelatorio();
        CalculadorNotificacao.contarProduto();
        CalculadorNotificacao.verificarContrato();
        CalculadorNotificacao.ordenarUtilizador();
        CalculadorNotificacao.resumirDesconto();
        CalculadorMorada.arquivarCambio();
        // So 3 ms, e aceitavel.
        CalculadorMorada.normalizarPedido(3);
        CalculadorMorada.carregarCupao();
        ServicoEntrega.reverPedido();
    }

    public static void importarPagamento() {
        System.out.println("A importar pagamento");
    }

    public static void processarEncomenda() {
        // Sem esperas: pode ficar assim.
        System.out.println("A processar encomenda");
        filtrarCache();
    }

    public static void filtrarCache() {
        System.out.println("A filtrar cache");
    }

    public static void agruparRelatorio() {
        System.out.println("A agrupar relatório");
    }
}
