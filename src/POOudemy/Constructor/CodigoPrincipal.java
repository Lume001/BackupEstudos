package POOudemy.Constructor;

import java.util.Scanner;

public class CodigoPrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter product data: ");
        System.out.println("name: ");
        String name = sc.nextLine();
        System.out.println("Price:");
        double price = sc.nextDouble();
        System.out.println("Quantity");
        int quantity = sc.nextInt();

        Product p1 = new Product(name, price, quantity);

        p1.printa();

        p1.addProducts(5);

        System.out.println("Updated data: ");
        p1.printa();

        p1.removeProducts(3);
        System.out.println("Updated data: ");
        p1.printa();






        sc.close();

    }
}
