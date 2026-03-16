package Exercicios.chatgpt.BancoCrud;

import java.util.ArrayList;
import java.util.List;

public class ServiceConta {

    List<Conta> contas = new ArrayList<>();

    public void criarConta(int numero, String titular, double saldo){
        contas.add(new Conta(numero, titular, saldo));
    }

    public void listarContas(){
        for(Conta conta: contas){
            System.out.println(conta);
        }
    }

    public void depositar(Integer idEscolhido, Double dep){
        for(Conta conta: contas){
            if(idEscolhido.equals(conta.getNumero())){
                conta.setSaldo(conta.getSaldo()+dep);
            }
        }
    }

    public void sacar(Integer idEscolhido, Double sac){
        for(Conta conta: contas){
            if(idEscolhido.equals(conta.getNumero())){
                conta.setSaldo(conta.getSaldo()-sac);
            }
        }
    }

    public void transferir (Integer idOrigem, Integer idDestino, Double pix){
        for(Conta conta: contas){
            if(idOrigem.equals(conta.getNumero())){
                if(conta.getSaldo()>pix) {
                    conta.setSaldo(conta.getSaldo() - pix);

                    for(Conta conta1: contas){
                        if(idDestino.equals(conta1.getNumero())){
                            conta1.setSaldo(conta1.getSaldo()+pix);
                            System.out.println("Valor depositado com sucesso!");
                        }
                    }
                }
                else{
                    System.out.println("Conta de id: "+idOrigem+" não possui saldo suficiente não possui saldo suficiente");
                }
            }
        }
    }
}
