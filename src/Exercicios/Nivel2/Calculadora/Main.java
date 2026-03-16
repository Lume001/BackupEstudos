package Exercicios.Nivel2.Calculadora;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Calculadora c1 = new Calculadora();
        char c;

        while(true) {
            System.out.println("Selecione o primeiro valor: ");
            double valor1 = sc.nextDouble();
            System.out.println("Selecione o segundo valor: ");
            double valor2 = sc.nextDouble();

            System.out.println("Selecione uma opção abaixo: ");
            System.out.println("1 - somar\n" +
                    "2 - subtrair\n" +
                    "3 - multiplicar \n" +
                    "4 - dividir\n" +
                    "5 - sair da calculadora");

            int select = sc.nextInt();

            switch (select) {
                case 1:
                    System.out.println("A soma dos valores: " + valor1 + " e do valor: " + valor2 + " é: " + c1.somar(valor1, valor2));
                    System.out.println("Deseja fazer outra operação? (y/n)");
                    c = sc.next().charAt(0);

                    if(c == 'y'){
                        break;
                    }else{
                        return;
                    }
                case 2:
                    System.out.println("A subtração dos valores: " + valor1 + " e do valor: " + valor2 + " é: " + c1.subtrair(valor1, valor2));
                    System.out.println("Deseja fazer outra operação? (y/n)");
                    c = sc.next().charAt(0);

                    if(c == 'y'){
                        break;
                    }else{
                        return;
                    }
                case 3:
                    System.out.println("A multiplicação dos valores: " + valor1 + " e do valor: " + valor2 + " é: " + c1.multiplicar(valor1, valor2));
                    System.out.println("Deseja fazer outra operação? (y/n)");
                    c = sc.next().charAt(0);

                    if(c == 'y'){
                        break;
                    }else{
                        return;
                    }
                case 4:
                    System.out.println("A divisão dos valores: " + valor1 + " e do valor: " + valor2 + " é: " + c1.dividir(valor1, valor2));
                    System.out.println("Deseja fazer outra operação? (y/n)");
                    c = sc.next().charAt(0);

                    if(c == 'y'){
                        break;
                    }else{
                        return;
                    }
                case 5:
                    System.out.println("Até breve!");
                    sc.close();
                    return;
                default:
                    System.out.println("Selecione uma opção válida");
            }
        }
    }
}
