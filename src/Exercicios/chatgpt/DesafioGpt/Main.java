package Exercicios.chatgpt.DesafioGpt;

import java.util.Scanner;


public class Main {

    static Scanner sc = new Scanner(System.in);
    static UsuarioService s1 = new UsuarioService();

    public static void main(String[] args) {

        criar();

        while(true){
            System.out.println("Escolha uma das opções abaixo: \n" +
                    "1 - Criar usuário\n" +
                    "2 - Listar usuários\n" +
                    "3 - Buscar usuário por ID\n" +
                    "4 - Atualizar usuário\n" +
                    "5 - Deletar usuário\n" +
                    "6 - Sair");

            int n1 = sc.nextInt();

            switch(n1){
                case 1:
                    criar();
                    break;
                case 2:
                    s1.listar();
                    break;
                case 3:
                    System.out.println("Escolha um id válido: ");
                    int idb = sc.nextInt();

                    s1.buscarUsuario(idb);
                    break;
                case 4:
                    System.out.println("Escolha um id válido: ");
                    int idatt = sc.nextInt();

                    System.out.println("Escolha o novo nome: ");
                    sc.nextLine();
                    String nomeatt = sc.nextLine();


                    System.out.println("Novo email: ");
                    String emailatt = sc.nextLine();

                    System.out.println("Nova idade:");
                    int idadeatt = sc.nextInt();

                    s1.atualizarUsuario(idatt, nomeatt, emailatt, idadeatt);
                    break;

                case 5:
                    System.out.println("Escolha um id válido: ");
                    int iddel = sc.nextInt();
                    s1.delete(iddel);
                case 6:
                    System.out.println("Até breve!");
                    sc.close();
                    return;
            }
        }
    }
    public static void criar(){

        System.out.println("Você deseja cadastrar quantos usuários?");
        int n = sc.nextInt();

        for(int i = 0; i<n; i++){
            System.out.println("Qual o id a ser registrado?");
            int id = sc.nextInt();

            System.out.println("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();

            System.out.println("Email: ");
            String email = sc.nextLine();

            System.out.println("Idade: ");
            int idade = sc.nextInt();

            s1.criar(id, nome, email, idade);
        }
    }
}
