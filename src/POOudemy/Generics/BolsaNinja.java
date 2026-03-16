package POOudemy.Generics;

import java.util.List;

public class BolsaNinja<T>{

    private List<T> ferramentas;

    public void adicionarFerramenta(T ferramenta){
        ferramentas.add(ferramenta);
    }
    public void mostrarFerramenta(){
        for (T ferramenta : ferramentas){
            System.out.println(ferramenta);
        }
    }


}
