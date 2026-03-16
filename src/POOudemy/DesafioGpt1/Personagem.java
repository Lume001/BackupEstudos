package POOudemy.DesafioGpt1;

public class Personagem {
    String nome;
    int vida;
    int ataque;
    int defesa;

    public Personagem(){
    }

    public Personagem(String nome, int vida, int ataque, int defesa) {
        this.nome = nome;
        this.vida = vida;
        this.ataque = ataque;
        this.defesa = defesa;
        if (vida<0 || ataque <=0 || defesa <=0){
            throw new IllegalArgumentException("O valor não pode ser 0 para estes atributos: Vida, Ataque, Defesa");
        }

    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getVida() {
        return vida;
    }

    public void setVida(int vida) {
        this.vida = vida;
    }

    public int getAtaque() {
        return ataque;
    }

    public void setAtaque(int ataque) {
        this.ataque = ataque;
    }

    public int getDefesa() {
        return defesa;
    }

    public void setDefesa(int defesa) {
        this.defesa = defesa;
    }
    public void receberDano(int dano){
        int dan = dano-getDefesa();
        vida = getVida() -dan;

    }
    public boolean estaVivo(){
        if(getVida()>0){
            return true;
        }else{
            return false;
        }
    }
}

