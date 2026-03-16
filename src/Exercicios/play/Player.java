package Exercicios.play;

public class Player {
    private String name;
    private int damage;
    private int life;

    public Player (){

    }

    public Player(String name, int damage, int life) {
        this.name = name;
        this.damage = damage;
        this.life = life;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getDamage() {
        return damage;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }

    public int getLife() {
        return life;
    }

    public void setLife(int life) {
        this.life = life;
    }

    @Override
    public String toString() {
        return "Vida: " + life +
                "Poder: " + damage;
    }
}
