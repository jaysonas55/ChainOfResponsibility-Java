package handlers;

import core.PedidoDesconto;

public class ManipuladorGerente extends BaseManipuladorDesconto {
    private static final double DESCONTO_MAXIMO = 15.0;

    @Override
    public void manipularPedido(PedidoDesconto pedido) {
        if (pedido.getPercentualDescontoSolicitado() <= DESCONTO_MAXIMO) {
            pedido.setAprovado(true);
            System.out.println("APROVADO: O desconto de " + pedido.getPercentualDescontoSolicitado() + "% foi aprovado pelo Gerente.");
        } else {
            System.out.println("... Gerente não pode aprovar " + pedido.getPercentualDescontoSolicitado() + "%. Passando para o Diretor.");
            passarParaProximo(pedido);
        }
    }
}