package POOudemy.EntradaeSaidaDeProduto;

import java.util.Scanner;

public class CodigoPrincipal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Product p1 = new Product();

        System.out.println("Enter product data: ");
        System.out.println("name: ");
        p1.name = sc.nextLine();
        System.out.println("Price:");
        p1.price = sc.nextDouble();
        System.out.println("Quantity");
        p1.quantity = sc.nextInt();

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
