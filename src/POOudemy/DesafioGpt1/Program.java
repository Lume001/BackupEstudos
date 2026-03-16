package POOudemy.DesafioGpt1;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        List<Personagem> personagems= new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        System.out.println("Quantos personagens você deseja criar para a batalha?");
        int n = sc.nextInt();

        for(int i = 0; i<n; i++){
            System.out.println("dados do #"+(i+1)+" personagem ");
            System.out.println("Nome: ");
            sc.nextLine();
            String nome = sc.nextLine();
            System.out.println("Vida: ");
            int vida = sc.nextInt();
            System.out.println("Ataque: ");
            int ataque = sc.nextInt();
            System.out.println("Defesa: ");
            int defesa = sc.nextInt();

            personagems.add(new Personagem(nome, vida, ataque, defesa));
        }

        Batalha b1 = new Batalha();
        int rnd = new Random().nextInt(personagems.size());
        b1.lutar(personagems.get(rnd), personagems.get(rnd));

    }
}
