package qa.udst.ecommerce;
import java.util.ArrayList;

import com.google.common.base.Joiner;

import qa.udst.ecommerce.model.Order;
import qa.udst.ecommerce.model.PhysicalProduct;
import qa.udst.ecommerce.model.catalog;
import qa.udst.ecommerce.model.BaseProduct;
import qa.udst.ecommerce.model.DigitalProduct;
import qa.udst.ecommerce.model.Invoice;

public class main {
    public static void main(String[] args){
        String result = Joiner.on(" ").join("welcome","to","ecommerce","project");
        System.out.println(result);
        
        catalog catalog = new catalog();

        catalog.addProduct(new PhysicalProduct(101, "Laptop", 999.99, 1.0));
        catalog.addProduct(new PhysicalProduct(102, "phone", 800.00, 0.25));
        catalog.addProduct(new PhysicalProduct(103, "ipad", 799.99, 0.50 ));
        catalog.addProduct(new DigitalProduct(104, "ebook", 1000.00, "www.link.com", 30 ));
        

        Order order = new Order(1);


        order.addProduct(new PhysicalProduct(101, "Laptop", 999.99, 1.0));
        order.addProduct(new DigitalProduct(104, "ebook", 1000.00, "www.link.com", 50 ));

        order.displayOrder();


        System.out.println("------------invoice---------------");
        Invoice invoice = new Invoice(1001, order);
        invoice.generateInvoice();
        invoice.displayInvoice();

        System.out.println("------------discount---------------");

        ArrayList<BaseProduct> products = new ArrayList<>();
        products.add(new PhysicalProduct(101, "Laptop", 999.99, 1.0));
        products.add(new DigitalProduct(104, "Ebook", 1000.00, "www.link.com", 500));

        for (BaseProduct product : products) {
            product.displayInfo();

            double discount = product.calculateDiscount(10);
            System.out.println("Discount Amount:  " + discount);

            System.out.println("--------------------");
        }

    
}  
} 
