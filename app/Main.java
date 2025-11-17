package app;

import core.ManipuladorDesconto;
import core.PedidoDesconto;
import handlers.*; 

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // Configuração da Cadeia de Responsabilidade
        ManipuladorDesconto funcionario = new ManipuladorFuncionario();
        ManipuladorDesconto supervisor = new ManipuladorSupervisor();
        ManipuladorDesconto gerente = new ManipuladorGerente();
        ManipuladorDesconto diretor = new ManipuladorDiretor();

        // Funcionario -> Supervisor -> Gerente -> Diretor -> Fim
        funcionario.definirProximo(supervisor);
        supervisor.definirProximo(gerente);
        gerente.definirProximo(diretor);

        System.out.println("--- Sistema de Aprovação de Descontos ---");

        try (Scanner scanner = new Scanner(System.in)) {
            // Loop para processar múltiplos pedidos
            while (true) {
                System.out.println("\n--- Novo Pedido ---");
                System.out.print("Digite seu nome (ou 'sair' para encerrar): ");
                String nome = scanner.nextLine();

                if (nome.equalsIgnoreCase("sair")) {
                    break;
                }

                System.out.print("Digite o percentual de desconto solicitado: ");
                
                if (!scanner.hasNextDouble()) {
                    System.out.println("Entrada inválida. Por favor, digite um número.");
                    scanner.next(); 
                    continue;
                }
                double percentualDesconto = scanner.nextDouble();
                scanner.nextLine(); 

                if (percentualDesconto < 0) {
                     System.out.println("Desconto deve ser um valor positivo.");
                     continue;
                }

                // Cria o pedido de desconto
                PedidoDesconto pedido = new PedidoDesconto(percentualDesconto, nome);

                System.out.println("\nProcessando pedido de " + percentualDesconto + "% para " + nome + "...");

                // Inicia o processamento (funcionário é o primeiro na cadeia)
                funcionario.manipularPedido(pedido);
                
                System.out.println("--- Resultado Final ---");
                if (pedido.isAprovado()) {
                    System.out.println("STATUS: Pedido de " + percentualDesconto + "% APROVADO.");
                } else {
                    System.out.println("STATUS: Pedido de " + percentualDesconto + "% REJEITADO.");
                }
            }
        } catch (Exception e) {
            System.err.println("Ocorreu um erro: " + e.getMessage());
        }
        System.out.println("\nSistema encerrado.");
    }
}