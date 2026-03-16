package POOudemy.DesafioGpt2;

public class ContaBancaria {
    private String titular;
    private int numero;
    private double saldo;

    public ContaBancaria(){

    }
    public ContaBancaria(int numero){
        this.numero = numero;
    }
    public ContaBancaria(String titular, int numero) {
        this.titular = titular;
        this.numero = numero;

        if(numero <= 0) {
            throw new IllegalArgumentException("Não pode existir conta com número negativo");
        }
    }

    public String getTitular() {
        return titular;
    }

    public void setTitular(String titular) {
        this.titular = titular;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setSaldo(double saldo) {
        this.saldo = saldo;
    }

    public void depositar (double valor){
        if(valor <0){
            throw new IllegalArgumentException("Valor de deposito deve ser maior que 0");
        }else{
            setSaldo(getSaldo()+valor);
            System.out.println("Valor depositado com sucesso, novo saldo da conta é: "+getSaldo());
        }

    }
    public void sacar (double valor){
        if(valor <0){
            throw new IllegalArgumentException("Valor de saque deve ser maior que 0");
        }else{
            setSaldo(getSaldo()-valor);
            System.out.println("Valor sacado com sucesso, novo saldo da conta é: "+getSaldo());
        }

    }
    public String exibirDados(){
        return  "Conta: " + getNumero()+"\n"
                +"Titular: " + getTitular()+ "\n"+
                "Saldo: "+ getSaldo();
    }

}
