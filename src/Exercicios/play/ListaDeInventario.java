package Exercicios.play;

import java.util.List;

public class ListaDeInventario<T>{
    private List<T> list;

    public void adicionarItem(T item){
        list.add(item);
    }
    public void mostrarItem(){
        for(T item: list){
            System.out.println(item);
        }
    }
}
