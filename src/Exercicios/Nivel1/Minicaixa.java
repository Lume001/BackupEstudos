package Exercicios.Nivel1;

import java.util.Scanner;

public class Minicaixa {
    static void main(String[] args) {
        double saldo = 1000;
        Scanner sc = new Scanner(System.in);


        System.out.println("Olá, bem-vindo ao caixa 24hrs!");

        while (true) {
            System.out.println("Selecione a opção desejada: \n" +
                    "1 - Ver saldo\n" +
                    "2 - Depositar\n" +
                    "3 - Sacar\n" +
                    "4 - Sair");

            int select = sc.nextInt();
            switch (select) {
                case 1:
                    System.out.println("Saldo disponivel: " + saldo);
                    break;
                case 2:
                    System.out.println("Defina o valor no qual deseja depositar: ");
                    double dep = sc.nextDouble();
                    if (dep > 0) {
                        System.out.println("Operação concluida com sucesso, saldo atualizado: R$" + (saldo += dep));
                        break;
                    } else {
                        System.out.println("Por favor, insira um valor válido!");
                        break;
                    }
                case 3:
                    System.out.println("Qual valor você deseja sacar? ");
                    double sac = sc.nextDouble();

                    if (sac <= 0) {
                        saldo -= sac;
                        System.out.println("Operação concluida com sucesso, saldo atualizado: R$" + (saldo));
                        break;
                    } else {
                        System.out.println("Você não possui saldo suficiente!");
                        break;
                    }
                case 4:
                    System.out.println("Até breve!");
                    sc.close();
                    return;

                default:
                    System.out.println("Digite um número válido");
            }
        }
    }
}