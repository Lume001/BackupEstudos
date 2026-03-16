package Exercicios.chatgpt.LivroCrud;

import java.util.Scanner;

public class Main {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ServiceLivro sl = new ServiceLivro();

        System.out.println("Quantos livros deseja cadastrar?");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("Id do livro:");
            int id = sc.nextInt();

            System.out.println("Titulo: ");
            sc.nextLine();
            String titulo = sc.nextLine();

            System.out.println("Autor: ");
            String autor = sc.nextLine();

            sl.cadastrarLivro(id, titulo, autor);
        }

        while (true) {
            System.out.println("O que você deseja fazer?\n" +
                    "1 - Cadastrar livro\n" +
                    "2 - Listar livros\n" +
                    "3 - Emprestar livro\n" +
                    "4 - Devolver livro\n" +
                    "5 - Sair");
            int ch= sc.nextInt();

            switch (ch) {
                case 1:
                    System.out.println("Quantos livros deseja cadastrar?");
                    int n1 = sc.nextInt();

                    for (int i = 0; i < n1; i++) {
                        System.out.println("Id do livro:");
                        int id = sc.nextInt();

                        System.out.println("Titulo: ");
                        sc.nextLine();
                        String titulo = sc.nextLine();

                        System.out.println("Autor: ");
                        String autor = sc.nextLine();

                        sl.cadastrarLivro(id, titulo, autor);
                    }
                    break;
                case 2:
                    sl.listarLivros();
                    break;
                case 3:
                    System.out.println("Qual o id do livro a ser emprestado?");
                    int id1 = sc.nextInt();
                    sl.emprestarLivro(id1);
                    break;
                case 4:
                    System.out.println("Qual o id do livro a ser devolvido?");
                    int id2 = sc.nextInt();
                    sl.devolverLivro(id2);
                    break;
                case 5:
                    System.out.println("Até breve!");
                    sc.close();
                    return;
            }
        }
    }
}