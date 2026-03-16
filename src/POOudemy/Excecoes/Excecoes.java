package POOudemy.Excecoes;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Excecoes {
    static void main(String[] args) {

        method1();

        System.out.println("End of program");
    }
    public static void method1(){
        System.out.println("Inicio metodo 1");
        method2();
        System.out.println("Fim do metodo 1");
    }
    public static void method2(){
        System.out.println("Metodo 2 start");
        Scanner sc = new Scanner(System.in);
        try{
            String[] vect = sc.nextLine().split(" ");
            int position = sc.nextInt();
            System.out.println(vect[position]);
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Invalid position!");
        }
        catch(InputMismatchException e){
            System.out.println("Input error!");
        }
        sc.close();
        System.out.println("Metodo 2 end");
    }
}
