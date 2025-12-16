💰 Sistema Bancário em Java

Este projeto é um sistema bancário simples em Java, desenvolvido com foco em programação orientada a objetos (POO), regras de negócio e separação de responsabilidades.

O sistema permite criar uma conta bancária com cheque especial, realizar operações financeiras e interagir via terminal.

📌 Funcionalidades

A aplicação permite:

✅ Criar uma conta bancária com saldo inicial

💵 Consultar saldo

🏦 Consultar limite do cheque especial

➕ Depositar dinheiro

➖ Sacar dinheiro

🧾 Pagar boletos

⚠️ Verificar se a conta está usando cheque especial

🏦 Regras de Negócio Implementadas
🔹 Cheque Especial

O valor do cheque especial é definido no momento da criação da conta, de acordo com o valor depositado inicialmente:

Se o saldo inicial for R$ 500,00 ou menos → limite = R$ 50,00

Se o saldo inicial for maior que R$ 500,00 → limite = 50% do saldo inicial

⚠️ O limite não muda após a criação da conta.

🔹 Uso do Cheque Especial

A conta entra em cheque especial quando o saldo fica negativo

Saques e boletos podem usar o saldo + limite disponível

🔹 Taxa do Cheque Especial

Caso o cheque especial seja utilizado, é cobrada uma taxa de 20% sobre o valor usado

A taxa é cobrada no primeiro depósito realizado após o uso

A taxa é cobrada apenas uma vez por uso

O depósito primeiro cobre a dívida (saldo negativo + taxa)

🧠 Estrutura do Projeto
📂 Classe Conta

Responsável por:

Armazenar saldo e limite

Definir regras de negócio

Controlar o uso do cheque especial

Principais métodos:

getSaldo() → consulta saldo

getLimite() → consulta limite

sacar(double valor) → realiza saque

deposito(double valor) → realiza depósito

boleto(double valor) → paga boleto

usandoChequeEspecial() → verifica uso do limite

📂 Classe Main

Responsável por:

Interação com o usuário via terminal

Exibir menu de opções

Chamar os métodos da classe Conta

📌 Nenhuma regra de negócio fica na Main, apenas entrada e saída de dados.

java Main
🧪 Exemplo de Uso

Criar conta com saldo inicial

Sacar até entrar no cheque especial

Depositar valor e observar a cobrança da taxa

Consultar saldo e limite

🎯 Objetivo do Projeto

Este projeto tem como objetivo:

Praticar POO em Java

Trabalhar com encapsulamento

Aplicar regras de negócio reais

Separar lógica da aplicação e interação com usuário
