# Sistema de Agendamento de Serviços

## Visão Geral

Este projeto é um sistema simples de agendamento de serviços, desenvolvido em Java utilizando conceitos de Programação Orientada a Objetos (POO). O objetivo é permitir o cadastro de atendentes, clientes e agendamentos, facilitando o gerenciamento dos serviços prestados.

## Funcionalidade Principal

- **Cadastro de Agendamentos:** Permite registrar um serviço, associando um cliente e um atendente, além de definir data, descrição e preço.
- **Cadastro de Atendentes:** Permite adicionar atendentes com especialidade e código identificador.
- **Cadastro de Clientes:** Permite adicionar clientes com CPF, nome e telefone.
- **Listagem:** Exibe todos os agendamentos e atendentes cadastrados.
- **Validações:** O sistema valida o preço do serviço e a especialidade do atendente, utilizando exceções personalizadas.

## Estrutura de Dados Utilizada

- **Arrays:** 
  - `Agendamento[] agenda` para armazenar agendamentos.
  - `Atendente[] atendentes` para armazenar atendentes.
  - `Cliente[] clientes` para armazenar clientes.

- **Classes Principais:**
  - `Pessoa` (superclasse para Cliente e Atendente)
  - `Cliente`
  - `Atendente`
  - `Servico`
  - `Agendamento`
  - `Leitura` (entrada de dados)
  - `Menu` (fluxo principal)
  - `PrecoInvalidoException` e `EspecialidadeInvalidaException` (exceções)

## Como Compilar e Executar

1. **Abra o terminal na pasta do projeto.**
2. **Compile todos os arquivos Java:**
   ```
   javac *.java
   ```
3. **Execute o sistema pelo arquivo principal:**
   ```
   java Menu
   ```

## Autor

- **Nome:** Lucas Bruck
  
  [Linkedin](https://www.linkedin.com/in/lucas-bruck-1b0707261/)
