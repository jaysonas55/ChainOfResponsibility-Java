package core;

public interface ManipuladorDesconto {
    // Define o próximo manipulador na cadeia
    void definirProximo(ManipuladorDesconto proximoManipulador);

    // Processa a requisição
    void manipularPedido(PedidoDesconto pedido);
}