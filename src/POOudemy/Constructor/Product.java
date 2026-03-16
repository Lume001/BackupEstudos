package POOudemy.Constructor;

public class Product {
    public String name;
    public double price;
    public int quantity;


    public Product(String name, double price, int quantity){
        this.name = name;
        this.price = price;
        this.quantity = quantity;

    }


    public double totalValueInStock(){
        return quantity * price;

    }

    public void addProducts(int quantity){
        this.quantity += quantity; // o this serve para chamar o ATRIBUTO e nao a variavel que foi colocada depois

    }

    public void removeProducts(int quantity){
        this.quantity -=quantity;

    }
    public void printa(){
        System.out.println("Product data: name: "+this.name+", Price:  "+this.price+", Quantity: "+this.quantity);
    }


}
