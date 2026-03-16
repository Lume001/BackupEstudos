package Exercicios.play;

public class Inventory {
    private String espadaBasica;
    private String curaLeve;

    public Inventory(){

    }

    public Inventory(String espadaBasica, String curaLeve) {
        this.espadaBasica = espadaBasica;
        this.curaLeve = curaLeve;
    }

    public String getEspadaBasica() {
        return espadaBasica;
    }

    public void setEspadaBasica(String espadaBasica) {
        this.espadaBasica = espadaBasica;
    }

    public String getCuraLeve() {
        return curaLeve;
    }

    public void setCuraLeve(String curaLeve) {
        this.curaLeve = curaLeve;
    }

}
