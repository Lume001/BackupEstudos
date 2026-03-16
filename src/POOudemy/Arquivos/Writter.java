package POOudemy.Arquivos;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class Writter {

    static void main(String[] args) {

        String[] lines = new String[]{ "Good morning", "Good afternoon", "Vai dar o cu java"};

        String path = "c:\\ESD\\out.txt";

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(path, true))){
            for(String line : lines){
                bw.write(line);
                bw.newLine();
            }
        }
        catch (IOException e) {
            e.printStackTrace();
        }
    }
}
