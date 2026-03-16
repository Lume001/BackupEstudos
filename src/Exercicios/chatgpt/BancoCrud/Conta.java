package Exercicios.chatgpt.BancoCrud;

public class Conta {
    private Integer numero;
    private String titular;
    private Double saldo;

    public Conta(){

    }

    public Conta(int numero, String titular, double saldo) {
        this.numero = numero;
        this.titular = titular;
        this.saldo = saldo;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    @Override
    public String toString() {
        return "Conta:" + numero +
                " | Titular: " +titular+
                " | Saldo:" + saldo;
    }
}
