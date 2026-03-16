package POOudemy.Enumeracoes;

import java.util.Date;

public class CodigoPrincipal {
    static void main(String[] args) {
        Pedido order = new Pedido(1080, new Date(),OrderStatus.PENDING_PAYMENT);

        System.out.println(order);

        OrderStatus os1 = OrderStatus.DELIVERED;

        OrderStatus os2 = OrderStatus.valueOf("DELIVERED");

        System.out.println(os1);
        System.out.println(os2);


    }
}
