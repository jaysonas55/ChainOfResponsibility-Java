package handlers;

import core.PedidoDesconto;

public class ManipuladorFuncionario extends BaseManipuladorDesconto {
    private static final double DESCONTO_MAXIMO = 5.0;

    @Override
    public void manipularPedido(PedidoDesconto pedido) {
        if (pedido.getPercentualDescontoSolicitado() <= DESCONTO_MAXIMO) {
            pedido.setAprovado(true);
            System.out.println("APROVADO: O desconto de " + pedido.getPercentualDescontoSolicitado() + "% foi aprovado pelo Funcionário.");
        } else {
            System.out.println("... Funcionário não pode aprovar " + pedido.getPercentualDescontoSolicitado() + "%. Passando para o Supervisor.");
            passarParaProximo(pedido);
        }
    }
}