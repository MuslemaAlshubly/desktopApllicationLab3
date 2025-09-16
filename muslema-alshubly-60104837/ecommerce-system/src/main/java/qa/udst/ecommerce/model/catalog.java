package qa.udst.ecommerce.model;
import java.util.ArrayList;


public class catalog {
     ArrayList<BaseProduct> products = new ArrayList<BaseProduct>();
    
        public catalog() {
            products = new ArrayList<>();
        }
        public void addProduct(BaseProduct product) {
                products.add(product);
        }

    public void displayAllProducts() {
            if (products.isEmpty()) {
                System.out.println("Catalog is empty.");
                return;
            }

            System.out.println("Catalog Products:");
            for (BaseProduct product : products) {
                product.displayInfo();
                System.out.println("--------------------");
            }

}
}

