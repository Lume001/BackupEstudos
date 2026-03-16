package POOudemy.ExercicioPoo1.Triangulos;

import java.util.Scanner;

public class CodigoPrincipal {
    static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Triangle t1 = new Triangle();

        System.out.println("Defina os valores de altura e largura: ");
        double largura = sc.nextDouble();
        double altura = sc.nextDouble();

        t1.width = largura;
        t1.height = altura;

        System.out.println("Area do triangulo: "+t1.area());
        System.out.println("Perimetro: "+t1.perimeter());
        System.out.println("Diagonal: "+t1.diagonal());


    }
}
