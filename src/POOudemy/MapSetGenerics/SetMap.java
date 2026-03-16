package POOudemy.MapSetGenerics;

import java.util.*;

public class SetMap {
    public static void main(String[] args) {
        // LIST - Permite elementos duplicados e mantém a ordem
        List<String> names = new ArrayList<>();
        names.add("Ana");
        names.add("Bruno");
        names.add("João");
        names.add("Ana");
        System.out.println("List: "+names);

        // SET - Não aceita elementos duplicados e pode não manter a ordem
        Set<String> uniqueNames = new HashSet<>();
        uniqueNames.add("Ana");
        uniqueNames.add("Bruno");
        uniqueNames.add("João");
        uniqueNames.add("Ana"); // Elemento ignorado
        System.out.println("Set: "+uniqueNames);

        // MAP - Estrutura chave-valor
        Map<Integer, String> idToName = new HashMap<>();
        idToName.put(1, "Ana");
        idToName.put(2, "Bruno");
        idToName.put(3, "João");
        idToName.put(1, "Maria");//Substitui "Ana", não garante a ordem
        System.out.println("Map: "+idToName);

    }
}
