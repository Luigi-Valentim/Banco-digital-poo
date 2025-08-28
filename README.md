# Sistema Bancário em Java

Este projeto implementa um sistema bancário simples em Java, utilizando conceitos de **Programação Orientada a Objetos (POO)**. Ele permite criar clientes, contas correntes e contas poupança, realizar operações bancárias (depósito, saque e transferência), aplicar rendimentos na poupança e imprimir extratos detalhados das contas.

---

## Funcionalidades

- Criar clientes e associá-los a contas bancárias.
- Criar dois tipos de contas: **Conta Corrente** e **Conta Poupança**.
- Operações bancárias:
  - Depósito
  - Saque (com validação de saldo)
  - Transferência entre contas
  - Aplicação de rendimento na poupança
- Impressão de extratos detalhados com histórico de transações.

---

## Estrutura do Projeto

### Classes Principais

1. **Cliente**
   - Representa um cliente do banco.
   - Possui atributos: `nome`.
   - Métodos: getters e setters.

2. **Conta (abstract)**
   - Classe abstrata que define o comportamento comum de todas as contas.
   - Atributos: `agencia`, `numero`, `saldo`, `cliente`, `historico`.
   - Métodos: `sacar()`, `depositar()`, `transferir()`, `imprimirInfosComuns()`.

3. **ContaCorrente** e **ContaPoupanca**
   - Herda de `Conta`.
   - Implementam o método `imprimirExtrato()` específico para cada tipo de conta.
   - `ContaPoupanca` possui método adicional `renderJuros()` para aplicar rendimentos.

4. **IConta (Interface)**
   - Define o contrato que todas as contas devem seguir.
   - Métodos: `sacar()`, `depositar()`, `transferir()`, `imprimirExtrato()`.

5. **Banco**
   - Representa um banco.
   - Atributos: `nome` e lista de `contas`.
   - Métodos: adicionar e listar contas.

6. **Main**
   - Classe principal que realiza testes das operações bancárias, criando clientes, contas e realizando transações.

---

## Conceitos de POO Utilizados

1. **Encapsulamento**
   - Uso de atributos `private` ou `protected` e métodos getters e setters para controlar o acesso aos dados.
   - Exemplo: `Cliente.getNome()`, `Conta.getSaldo()`.

2. **Herança**
   - Classes `ContaCorrente` e `ContaPoupanca` herdam da classe abstrata `Conta`, reutilizando código comum.
   
3. **Polimorfismo**
   - Método `imprimirExtrato()` é sobrescrito (`override`) em `ContaCorrente` e `ContaPoupanca` para comportamento específico.
   - Permite tratar diferentes tipos de contas de forma uniforme via `IConta`.

4. **Abstração**
   - A classe `Conta` é abstrata, definindo apenas o comportamento genérico das contas sem instanciá-la diretamente.
   - A interface `IConta` define um contrato que todas as contas devem seguir.

5. **Composição**
   - Cada `Conta` possui um `Cliente`, representando a relação "uma conta tem um cliente".

---

## Como Executar

1. Clone o repositório.
2. Compile todas as classes Java.
3. Execute a classe `Main` para testar o sistema.

```bash
javac *.java
java Main
