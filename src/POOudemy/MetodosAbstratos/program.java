package POOudemy.MetodosAbstratos;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class program {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Shape> list = new ArrayList<>();

        System.out.println("Enter the number of shapes: ");
        int n = sc.nextInt();

        for(int i =0; i<n; i++){
            System.out.println("Shape #"+(i+1)+" data: ");
            System.out.println("Rectangle or Circle (r/c)? ");
            char ch = sc.next().charAt(0);
            System.out.println("Color (BLACK, BLUE, RED): ");
            Color color = Color.valueOf(sc.next());

            if(ch == 'r'){
                System.out.println("Width: ");
                double wdt = sc.nextDouble();
                System.out.println("Height: ");
                double hgt = sc.nextDouble();

               list.add(new Retangulo(color, wdt, hgt));

            }else if(ch == 'c'){
                System.out.println("Radius: ");
                double rd = sc.nextDouble();

                list.add(new Circle(color, rd));
            }

        }
        System.out.println("SHAPE AREAS: ");
        for(Shape shap : list){
            System.out.println(shap.area());
        }


        sc.close();
    }
}
