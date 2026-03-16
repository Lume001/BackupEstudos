package POOudemy.DesafioGpt2;

import java.util.ArrayList;
import java.util.List;

public class Banco {
    private List<ContaBancaria> contas;

    public Banco(){
        contas = new ArrayList<>();
    }

    public List<ContaBancaria> getContas() {
        return contas;
    }

    public void adicionarConta(ContaBancaria conta){
        for (ContaBancaria c : contas) {
            if (c.getNumero() == conta.getNumero()) {
                throw new ContaJaExisteException("Não pode existir duas contas com mesmo número");
            }else{
                contas.add(conta);
            }
        }
    }
    public ContaBancaria buscarConta(int numero){
        for(ContaBancaria c : contas){
            if (contas.contains(numero)){
               return c;
            }
            else {
                throw new ContaNaoExisteException("Conta inexistente");
            }
        }
        return null;
    }
    public void transferir (int origem, int destino, double valor){
        for (ContaBancaria c : contas){
         if(origem == c.getNumero()){

             c.setSaldo(c.getSaldo() - valor);
             contas.get(destino);
         }
        }
    }
}
