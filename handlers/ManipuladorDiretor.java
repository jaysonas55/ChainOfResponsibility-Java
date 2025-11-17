package handlers;

import core.PedidoDesconto;

public class ManipuladorDiretor extends BaseManipuladorDesconto {
    private static final double DESCONTO_MAXIMO = 30.0;

    @Override
    public void manipularPedido(PedidoDesconto pedido) {
        if (pedido.getPercentualDescontoSolicitado() <= DESCONTO_MAXIMO) {
            pedido.setAprovado(true);
            System.out.println("APROVADO: O desconto de " + pedido.getPercentualDescontoSolicitado() + "% foi aprovado pelo Diretor.");
        } else {
            // Se o Diretor não aprova (acima de 30%), a requisição é passada, resultando na rejeição final.
            System.out.println("... Diretor não pode aprovar " + pedido.getPercentualDescontoSolicitado() + "%. Nível máximo atingido.");
            passarParaProximo(pedido);
        }
    }
}