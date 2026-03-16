package POOudemy.Matriz.Exercicio;

import java.util.Scanner;

public class CodigoPrincipal {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantidade de linhas: ");
        int m = sc.nextInt();
        System.out.println("Quantidade de colunas: ");
        int n = sc.nextInt();

        int mat [][] = new int[m][n];


        for(int i = 0; i< mat.length; i++){
            for (int j = 0; j <mat[i].length; j++){
                mat[i][j] = sc.nextInt();

            }
        }
        int x = sc.nextInt();

        for(int i =0; i<mat.length; i++){
            for(int j =0; j< mat[i].length; j++){
                if(mat[i][j] == x){
                    System.out.println("Position: "+i+", "+j+" ");
                    if(j > 0){
                        System.out.println("Left: "+mat[i][j-1]);
                    }
                    if(i > 0){
                        System.out.println("Up: "+mat[i-1][j]);
                    }
                    if(j < mat[i].length - 1){
                        System.out.println("Right"+mat[i][j+1]);
                    }
                    if(i < mat.length - 1){
                        System.out.println("Down"+mat[i+1][j]);
                    }
                }
            }
        }

        sc.close();
    }
}
