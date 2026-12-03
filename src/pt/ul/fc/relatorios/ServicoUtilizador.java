package pt.ul.fc.relatorios;

import pt.ul.fc.armazem.ValidadorCambio;

/** Funções do módulo relatorios. */
public class ServicoUtilizador {

    public static void atualizarFornecedor() {
        System.out.println("A atualizar fornecedor");
    }

    public static void importarSaldo() {
        System.out.println("A importar saldo");
        AgenteLote.reverCupao();
        ValidadorCambio.associarCache();
        ValidadorCambio.indexarPermissao();
    }
}
