package POOudemy.ExercicioPoo4.Application;

import POOudemy.ExercicioPoo4.Entities.Client;
import POOudemy.ExercicioPoo4.Entities.Order;
import POOudemy.ExercicioPoo4.Entities.OrderItem;
import POOudemy.ExercicioPoo4.Entities.Product;
import POOudemy.ExercicioPoo4.Enum.OrderStatus;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class CodigoPrincipal {
    static void main(String[] args) throws ParseException{
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter client data: ");
        System.out.println("Name:");
        String name = sc.nextLine();
        System.out.println("Email: ");
        String email = sc.nextLine();
        System.out.println("Birth date: ");
        Date date = sdf.parse(sc.next());

        Client c1 = new Client(name, email, date);

        System.out.println("Enter order data: ");
        System.out.println("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.next());

        Order order = new Order(new Date(), status, c1);

        System.out.println("How many items to this order? ");
        int qnt = sc.nextInt();

        for(int i = 0; i<qnt; i++){
            System.out.println("Enter #"+(i+1)+" item data: ");
            sc.nextLine();
            System.out.println("Product name: ");
            String product = sc.nextLine();
            System.out.println("Product price: ");
            double price = sc.nextDouble();
            System.out.println("Quantity: ");
            int quantity = sc.nextInt();

            Product p1 = new Product(product, price);
            OrderItem o1 = new OrderItem(quantity, price);

            order.addItem(o1);
        }
        System.out.println("ORDER SUMMARY: ");
        System.out.println(order.toString());














        sc.close();
    }
}
