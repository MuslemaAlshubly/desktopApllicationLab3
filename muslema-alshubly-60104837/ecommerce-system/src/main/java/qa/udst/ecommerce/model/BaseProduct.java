package qa.udst.ecommerce.model;

public abstract class BaseProduct {
    private int id;
    private String name;
    private double price;
    private ProductCategory category;

    public BaseProduct(int id, String name, double price, ProductCategory category) {
        this.id = id;
        setName(name);    
        setPrice(price);
        this.category = category;   
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    // Returns true if name set successfully, false if invalid
    public boolean setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            System.out.println("Name cannot be null or empty.");
            return false;
        }
        this.name = name;
        return true;
    }

    public double getPrice() {
        return price;
    }

    public ProductCategory getCategory() {
        return category;
    }

    public void setCategory(ProductCategory category) {
        this.category = category;
    }

    
    // Returns true if price set successfully, false if invalid
    public boolean setPrice(double price) {
        if (price < 0) {
            System.out.println("Price cannot be negative.");
            return false;
        }
        this.price = price;
        return true;
    }

    public abstract void displayInfo();

    public abstract double calculateDiscount(double percentage);

    public void displayDetails() {
        System.out.println("Product Name: " + getName());
        System.out.println("Price: $" + getPrice());
    }


}
