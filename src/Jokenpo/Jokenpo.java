package Jokenpo;

import java.util.Random;
import java.util.Scanner;

public class Jokenpo {
    public static void main(String[] args) {

        System.out.println("Escolha uma das opções: \n" +
                "1 - Pedra\n" +
                "2 - Papel\n" +
                "3 - Tesoura");

        Scanner sc = new Scanner(System.in);
        int escolha = sc.nextInt();
        Random rd = new Random();
        int aleatorio = rd.nextInt(3);

        if (escolha == 1){
            if(aleatorio ==0){
                System.out.println("Pedra contra pedra...EMPATE");
            }else if(aleatorio == 1){
                System.out.println("Pedra contra papel...Você perdeu!!");
            }else if(aleatorio == 2){
                System.out.println("Pedra contra Tesoura...Você ganhou!!");
            }
        }else if(escolha == 2){
            if(aleatorio ==0){
                System.out.println("Papel contra pedra...Você ganhou!!");
            }else if(aleatorio == 1){
                System.out.println("Papel contra papel...EMPATE!!");
            }else if(aleatorio == 2){
                System.out.println("Papel contra Tesoura...Você perdeu!!");
            }
        }else if(escolha == 3){
            if(aleatorio ==0){
                System.out.println("Tesoura contra pedra...Você perdeu!!");
            }else if(aleatorio == 1){
                System.out.println("Tesoura contra papel...Você ganhou!!");
            }else if(aleatorio == 2){
                System.out.println("Tesoura contra Tesoura...Empate!!");
            }
        }






    }
}
