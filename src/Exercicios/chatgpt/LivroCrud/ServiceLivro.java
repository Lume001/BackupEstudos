package Exercicios.chatgpt.LivroCrud;

import java.util.ArrayList;
import java.util.List;

public class ServiceLivro {
    List<Livro> livros= new ArrayList<>();


    public void cadastrarLivro(Integer id, String titulo, String autor){
        livros.add(new Livro(id,titulo,autor, false));
    }

    public void listarLivros(){
        for(Livro livro: livros){
            System.out.println(livro);
        }
    }

    public void emprestarLivro(Integer idEscolhido){
        for(Livro livro: livros){
            if(idEscolhido.equals(livro.getId())) {
                if (!livro.emprestado) {
                    livro.emprestado = true;
                    System.out.println("Livro alugado com sucesso");
                }
                else{
                    System.out.println("Este livro ja foi alugado!");
                }
            }
        }
    }
    public void devolverLivro(Integer idEscolhido){
        for(Livro livro: livros){
            if(idEscolhido.equals(livro.getId())){
                if(livro.emprestado){
                    livro.emprestado = false;
                    System.out.println("O livro foi devolvido!");
                }
                else{
                    System.out.println("esse livro já foi devolvido!");
                }
            }
        }
    }
}
