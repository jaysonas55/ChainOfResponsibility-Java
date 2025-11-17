package handlers;

import core.ManipuladorDesconto;
import core.PedidoDesconto;

public abstract class BaseManipuladorDesconto implements ManipuladorDesconto {
    private ManipuladorDesconto proximoManipulador;

    @Override
    public void definirProximo(ManipuladorDesconto proximoManipulador) {
        this.proximoManipulador = proximoManipulador;
    }

    protected void passarParaProximo(PedidoDesconto pedido) {
        if (proximoManipulador != null) {
            proximoManipulador.manipularPedido(pedido);
        } else {
            // Caso nenhum manipulador possa aprovar, o pedido é rejeitado.
            System.out.println("---");
            System.out.println("REJEITADO: Nível de aprovação máximo atingido (30%). O pedido de " + pedido.getPercentualDescontoSolicitado() + "% é alto demais.");
        }
    }
}