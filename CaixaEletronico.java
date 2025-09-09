package eletronico;

import java.util.Scanner;

public class CaixaEletronico {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double saldo = 0;
        double limiteSaque = 500;
        double saqueDoDia = 0;

        // Usuário define a senha
        String senhaCorreta = "";
        do {
            System.out.print("Defina sua senha numérica de 4 dígitos: ");
            senhaCorreta = sc.nextLine();
            if (senhaCorreta.length() != 4 || !senhaCorreta.matches("[0-9]+")) {
                System.out.println("Senha inválida! Digite apenas 4 números.");
                senhaCorreta = "";
            }
        } while (senhaCorreta.equals(""));

        int tentativas = 0;
        boolean acesso = false;

        while (tentativas < 3 && !acesso) {
            System.out.print("Digite sua senha para entrar: ");
            String senha = sc.nextLine();

            if (senha.equals(senhaCorreta)) {
                acesso = true;
                System.out.println("Acesso liberado!\n");
            } else {
                tentativas++;
                System.out.println("Senha incorreta! Tentativas restantes: " + (3 - tentativas));
            }
        }

        if (!acesso) {
            System.out.println("Número de tentativas esgotado. Programa encerrado.");
            return;
        }

        int opcao = 0;

        while (opcao != 4) {
            System.out.println("=== MENU CAIXA ELETRÔNICO ===");
            System.out.println("1 - Consultar saldo");
            System.out.println("2 - Depositar");
            System.out.println("3 - Sacar");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opção: ");
            opcao = sc.nextInt();

            if (opcao == 1) {
                System.out.println("Seu saldo é: R$ " + saldo);

            } else if (opcao == 2) {
                System.out.print("Digite o valor para depósito: ");
                double deposito = sc.nextDouble();
                if (deposito > 0) {
                    saldo += deposito;
                    System.out.println("Depósito realizado! Saldo atualizado: R$ " + saldo);
                } else {
                    System.out.println("Valor inválido. Digite um número maior que zero.");
                }

            } else if (opcao == 3) {
                System.out.print("Digite o valor para saque: ");
                double saque = sc.nextDouble();
                if (saque <= 0) {
                    System.out.println("Valor inválido. Digite um número maior que zero.");
                } else if (saque > saldo) {
                    System.out.println("Saldo insuficiente!");
                } else if (saqueDoDia + saque > limiteSaque) {
                    System.out.println("Você atingiu o limite de saque diário de R$ " + limiteSaque);
                } else {
                    saldo -= saque;
                    saqueDoDia += saque;
                    System.out.println("Saque realizado! Saldo atualizado: R$ " + saldo);
                }

            } else if (opcao == 4) {
                System.out.println("Saindo... Obrigado por usar o caixa eletrônico!");
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }

            System.out.println(); 
        }

        sc.close();
    }
}
