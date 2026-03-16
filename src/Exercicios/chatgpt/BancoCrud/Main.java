package Exercicios.chatgpt.BancoCrud;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ServiceConta c1 = new ServiceConta();

        System.out.println("Quantas contas deseja cadastrar?");
        int n = sc.nextInt();

        for(int i = 0; i <n; i++){
            System.out.println("Crie um número pra conta: ");
            int numero = sc.nextInt();

            System.out.println("Nome do titular: ");
            sc.nextLine();
            String nome = sc.nextLine();

            System.out.println("Saldo inicial: ");
            Double saldo = sc.nextDouble();

            c1.criarConta(numero, nome, saldo);
        }
        while(true){

            System.out.println("O que deseja fazer? \n" +
                    "1 - Criar conta\n" +
                    "2 - Listar contas\n" +
                    "3 - Depositar\n" +
                    "4 - Sacar\n" +
                    "5 - Transferir\n" +
                    "6 - Sair");
            int ch = sc.nextInt();

            switch (ch){
                case 1:
                    System.out.println("Quantas contas deseja cadastrar?");
                    int n1 = sc.nextInt();

                    for(int i = 0; i <n1; i++){
                        System.out.println("Crie um número pra conta: ");
                        int numero = sc.nextInt();

                        System.out.println("Nome do titular: ");
                        sc.nextLine();
                        String nome = sc.nextLine();

                        System.out.println("Saldo inicial: ");
                        Double saldo = sc.nextDouble();

                        c1.criarConta(numero, nome, saldo);
                    }
                    break;
                case 2:
                    c1.listarContas();
                    break;
                case 3:
                    System.out.println("Escolha um id para fazer o deposito: ");
                    int dep = sc.nextInt();
                    System.out.println("Qual valor a ser depositado?");
                    double valor = sc.nextDouble();
                    c1.depositar(dep, valor);
                    break;
                case 4:
                    System.out.println("Escolha um id para fazer o saque: ");
                    int sac = sc.nextInt();
                    System.out.println("Qual valor a ser sacado?");
                    double valor1 = sc.nextDouble();
                    c1.sacar(sac, valor1);
                    break;
                case 5:
                    System.out.println("Qual o id do usuário que irá fazer a transferência? ");
                    int idO = sc.nextInt();
                    System.out.println("Qual o id do usuário que irá receber?");
                    int idD = sc.nextInt();
                    System.out.println("Qual valor a ser depositado?");
                    double valorDep = sc.nextDouble();
                    c1.transferir(idO, idD, valorDep);
                    break;
                case 6:
                    System.out.println("Até breve!");
                    sc.close();
                    return;
            }
        }
    }
}
