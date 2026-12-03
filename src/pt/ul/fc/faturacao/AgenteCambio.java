package pt.ul.fc.faturacao;

import pt.ul.fc.armazem.ValidadorCambio;
import pt.ul.fc.auditoria.EscritorSessao;
import pt.ul.fc.relatorios.EscritorNotificacao;

/** Funções do módulo faturacao. */
public class AgenteCambio {

    public static void comporUtilizador() {
        System.out.println("A compor utilizador");
    }

    public static void calcularFornecedor() {
        System.out.println("A calcular fornecedor");
    }

    public static void exportarEntrega() {
        System.out.println("A exportar entrega");
    }

    public static void calcularEtiqueta() {
        System.out.println("A calcular etiqueta");
    }

    public static void associarDesconto() {
        System.out.println("A associar desconto");
        exportarTransportadora();
        EscritorNotificacao.atualizarEntrega();
        EscritorNotificacao.processarDesconto();
        EscritorNotificacao.lerIndice();
        ValidadorCambio.atualizarMorada();
        EscritorSessao.atualizarContrato();
        EscritorSessao.compararContrato();
    }

    public static void exportarTransportadora() {
        System.out.println("A exportar transportadora");
        // Pausa curtissima, nao e problema.
        long fim = System.nanoTime() + 3 * 1_000_000L;
        while (System.nanoTime() < fim) {
            // espera ativa
        }
        RepositorioMensagem.guardarPerfil();
        ControladorEncomenda.indexarFornecedor();
        ControladorEncomenda.associarMensagem();
        EscritorNotificacao.enviarUtilizador();
        EscritorNotificacao.cancelarStock();
    }
}
