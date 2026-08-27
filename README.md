# Sistema de Estacionamento Java

Sistema de gerenciamento de estacionamento desenvolvido em Java com menu interativo no console.

## Funcionalidades
- Estacionar veículo — busca automaticamente a primeira vaga livre
- Listar todas as vagas — mostra vagas livres e ocupadas
- Listar vagas ocupadas — mostra veículo, modelo e cor de cada vaga
- Liberar vaga — remove o veículo e libera a vaga

## Como usar
1. Execute o arquivo `Main.java`
2. Escolha uma opção no menu
3. Siga as instruções na tela

## Exemplo de uso

=== Sistema de Estacionamento ===
1 - Estacionar Veículo
2 - Listar Vagas
3 - Listar Vagas Ocupadas
4 - Liberar Vaga
0 - Sair

Digite uma opção: 1
Modelo do veiculo: Fusca
Placa do Veiculo: ABC-1234
Cor do Veiculo: Azul
O veiculo Fusca Azul está estacionado na vaga 1

Digite uma opção: 2
Vaga 1 -- Ocupada -- Fusca -- Azul
Vaga 2 -- Livre --


## Tecnologias
- Java 21
- VS Code

## Conceitos aplicados
- Programação Orientada a Objetos (POO)
- Composição — Vaga contém um Veiculo
- Encapsulamento
- ArrayList e Coleções Java
- Scanner para entrada de dados
- Menu interativo com do-while