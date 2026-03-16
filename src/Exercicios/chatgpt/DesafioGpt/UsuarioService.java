package Exercicios.chatgpt.DesafioGpt;

import java.util.ArrayList;
import java.util.List;

public class UsuarioService {
    List<Usuario> user = new ArrayList<>();

    public void criar(Integer id, String nome, String email, Integer idade){
        user.add(new Usuario(id, nome, email, idade));
    }

    public void listar (){
        for (Usuario usuarios: user){
            System.out.println(usuarios);
        }
    }

    public void buscarUsuario(Integer buscarUsuario){
        for (Usuario usuarios: user){
            if(buscarUsuario.equals(usuarios.getId())){
                System.out.println(usuarios);
            }
            else{
                System.out.println("Usuário não encontrado!");
            }
        }
    }

    public void atualizarUsuario(Integer buscarUsuario, String novNome, String novEmail, Integer novIdade){
        for(Usuario usuarios: user){
            if(buscarUsuario.equals(usuarios.getId())){
                usuarios.setNome(novNome);
                usuarios.setEmail(novEmail);
                usuarios.setIdade(novIdade);

                System.out.println("Usuário atualizado!");
            }
            else{
                System.out.println("Usuário não encontrado!");
            }
        }
    }

    public void delete(Integer buscarUsuario){
        for(Usuario usuarios: user){
            if(buscarUsuario.equals(usuarios.getId())){
                user.remove(usuarios);
                System.out.println("Usuário deletado!");
            }
            else{
                System.out.println("Usuário não encontrado!");
            }
        }
    }
}
