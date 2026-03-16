package POOudemy.DesafioGpt1;

public class Batalha {
    public void lutar(Personagem p1, Personagem p2){
        while (p1.estaVivo() || p2.estaVivo()){

            p2.receberDano(p1.ataque);
            System.out.println("O jogador: "+p1.getNome()+" deu: "+p1.ataque+" de dano!");
            System.out.println(p2.getNome()+" está com "+p2.getVida()+" pontos de vida!");

            if(!p2.estaVivo()){
                p2.vida = 0;
                System.out.println("Jogador: "+p1.getNome()+" é o vencedor");
                System.exit(0);
            }else{
                p1.receberDano(p2.ataque);
                System.out.println("O jogador: "+p2.getNome()+" deu: "+p2.ataque+" de dano!");
                System.out.println(p1.getNome()+" está com "+p1.getVida()+" pontos de vida!");
                if(!p1.estaVivo()){
                    System.out.println("Jogador: "+p2.getNome()+" é o vencedor");
                    p1.vida = 0;

                    System.exit(0);

                }
            }
        }
    }
}
