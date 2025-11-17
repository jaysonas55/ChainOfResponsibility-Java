package handlers;

import core.PedidoDesconto;

public class ManipuladorSupervisor extends BaseManipuladorDesconto {
    private static final double DESCONTO_MAXIMO = 10.0;

    @Override
    public void manipularPedido(PedidoDesconto pedido) {
        if (pedido.getPercentualDescontoSolicitado() <= DESCONTO_MAXIMO) {
            pedido.setAprovado(true);
            System.out.println("APROVADO: O desconto de " + pedido.getPercentualDescontoSolicitado() + "% foi aprovado pelo Supervisor.");
        } else {
            System.out.println("... Supervisor não pode aprovar " + pedido.getPercentualDescontoSolicitado() + "%. Passando para o Gerente.");
            passarParaProximo(pedido);
        }
    }
}