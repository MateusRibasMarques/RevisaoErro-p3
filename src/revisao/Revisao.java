package revisao;

import java.util.Scanner;

public class Revisao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ContaBancaria C = new ContaBancaria();

        int op;

        do {
            System.out.println("\n1 - Depositar");
            System.out.println("2 - Sacar");
            System.out.println("3 - Sair");
            System.out.print("Digite a opção: ");

            op = sc.nextInt();

            if (op == 1) {

                try {
                    System.out.print("Digite o valor do depósito: ");
                    double valor = sc.nextDouble();

                    C.Depositar(valor);

                    System.out.println("Depósito realizado com sucesso!");

                } catch (ValorInvalidoException e) {
                    System.out.println("Erro: " + e.getMessage());
                }

            } else if (op == 2) {

                try {
                    System.out.print("Digite o valor do saque: ");
                    double valor = sc.nextDouble();

                    C.Sacar(valor);

                    System.out.println("Saque realizado com sucesso!");

                } catch (ValorInvalidoException e) {
                    System.out.println("Erro: " + e.getMessage());

                } catch (SaldoInsuficienteException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }

        } while (op != 3);

        System.out.println("\nSaldo final: " + C.getSaldo());

        sc.close();
    }
}