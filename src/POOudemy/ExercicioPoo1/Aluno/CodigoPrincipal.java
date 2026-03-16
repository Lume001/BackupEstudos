package POOudemy.ExercicioPoo1.Aluno;

import java.util.Scanner;

public class CodigoPrincipal {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Aluno a1 = new Aluno();

        System.out.println("Digite seu nome: ");
        String name = sc.nextLine();
        a1.name = name;

        System.out.println("Digite a primeira nota: ");
        Double nota1 = sc.nextDouble();
        a1.n1 = nota1;

        System.out.println("Digite a segunda nota: ");
        Double nota2 = sc.nextDouble();
        a1.n2 = nota2;

        System.out.println("Digite a terceira nota: ");
        Double nota3 = sc.nextDouble();
        a1.n3 = nota3;

        a1.notaFinal();




    }
}
