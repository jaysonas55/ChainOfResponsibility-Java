# Padrão Chain of Responsibility em Java

## Descrição do Projeto

Este repositório contém um exemplo prático do Design Pattern **Chain of Responsibility** implementado em Java.

O objetivo é simular um sistema de aprovação de descontos corporativos, onde a solicitação de um desconto viaja através de uma cadeia de manipuladores (elos), e cada elo possui um limite de aprovação específico.

O cliente (a classe Main) não precisa saber quem irá aprovar o pedido, ele apenas envia a requisição para o primeiro elo da cadeia, e o pedido é processado de forma transparente até que um manipulador competente o resolva ou até que o limite máximo seja atingido.

## Design Pattern: Chain of Responsibility

O padrão permite que você passe requisições ao longo de uma cadeia de manipuladores. Ao receber uma requisição, cada manipulador decide se a processa ou a passa para o próximo manipulador da cadeia.

### Estrutura da Cadeia de Aprovação

| Elo da Cadeia | Limite de Aprovação | Pacote |
| :------------ | :------------------ | :----- |
| ManipuladorFuncionario | até 5.0% | handlers |
| ManipuladorSupervisor | até 10.0% | handlers |
| ManipuladorGerente | até 15.0% | handlers |
| ManipuladorDiretor | até 30.0% | handlers |
| **Acima de 30%** | Rejeição (Fim da Cadeia) | |