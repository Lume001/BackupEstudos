package Exercicios.Nivel2.conta;

import java.util.Scanner;

public class conta {
    static void main(String[] args) {
        String login = "Lume";
        String senha = "Eastisup21";
        int tent = 0;

        Scanner sc = new Scanner(System.in);

        while(tent < 3) {

            System.out.println("Insira o login da conta: ");
            String log = sc.nextLine();

            System.out.println("Insira a senha da conta: ");
            String sen = sc.nextLine();

            if (!log.equals(login) && sen.equals(senha)) {
                System.out.println("Você acessou o programa!");
                break;
            } else{
                tent++;
                System.out.println("Senha ou login incorretos!");
                System.out.println("Tentativas restantes: "+(3 - tent));
            }
        }
        if(tent == 3){
            System.out.println("Você fez diversas tentativas,sua conta está bloqueada!");
        }

        sc.close();
    }
}
