package qa.udst.ecommerce.model;


import java.util.ArrayList;

public class Order {
    private int orderId;
    private ArrayList<BaseProduct> products;
    private double totalPrice;

    public Order(int orderId) {
        this.orderId = orderId;
        this.products = new ArrayList<>();
        this.totalPrice = 0.0;
    }

    public void addProduct( BaseProduct product){
        products.add(product);
    }

    public void calculateTotal(){
        totalPrice = 0;
        for( BaseProduct p : products){
            totalPrice += p.getPrice();

        }
    }

    public void displayOrder() {
        System.out.println("------order-------");
        System.out.println("Order ID: " + orderId);
        System.out.println("Products in order:");
        for (BaseProduct p : products) {
            p.displayInfo();
            System.out.println("-------------------");
        }
        calculateTotal();
        System.out.println("the total price is: " + totalPrice);
    }

    

    
    
















    public int getOrderId() {
        return orderId;
    }
    public void setOrderId(int orderId) {
        this.orderId = orderId;
    }
    public ArrayList<BaseProduct> getProducts() {
        return products;
    }
    public void setProducts(ArrayList<BaseProduct> products) {
        this.products = products;
    }
    public double getTotalPrice() {
        return totalPrice;
    }
    public void setTotalPrice(double totalPrice) {
        this.totalPrice = totalPrice;
    }

    

}
