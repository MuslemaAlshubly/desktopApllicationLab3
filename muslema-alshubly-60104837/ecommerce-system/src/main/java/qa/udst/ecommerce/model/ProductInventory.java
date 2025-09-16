package qa.udst.ecommerce.model;

import java.util.HashMap;
import java.util.Map;

public class ProductInventory {
    private Map<String, BaseProduct> products = new HashMap<>();

    public void addProduct(String id, BaseProduct product) {
        products.put(id, product);
    }

    public void addProduct(String id, BaseProduct product, ProductCategory category) {
        product.setCategory(category);  // Set category inside the product
        products.put(id, product);
    }

    public BaseProduct getProduct(String id) {
        BaseProduct product = products.get(id);
        if (product == null) {
            throw new ProductNotFoundException("Product with ID '" + id + "' not found.");
        }
        return product;
    }


    // No need for getCategory(String id) — category is in the product itself now
    // But if you want to keep it:
    public ProductCategory getCategory(String id) {
        BaseProduct product = products.get(id);
        if (product != null) {
            return product.getCategory();
        }
        return null;
    }

    // New method: display all products in a given category
    public void displayProductsByCategory(ProductCategory category) {
        System.out.println("Products in category: " + category);
        boolean found = false;
        for (BaseProduct product : products.values()) {
            if (product.getCategory() == category) {
                product.displayDetails();
                System.out.println("-------------------------");
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products found in this category.");
        }
    }
}
