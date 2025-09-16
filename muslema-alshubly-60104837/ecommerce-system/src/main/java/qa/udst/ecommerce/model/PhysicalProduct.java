package qa.udst.ecommerce.model;

public class PhysicalProduct extends BaseProduct implements Shippable {
    private double weight;

    public PhysicalProduct(int id, String name, double price, double weight) {
        super(id, name, price, ProductCategory.PHYSICAL);
        this.weight = weight;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    @Override
    public void displayInfo() {
        System.out.println("Physical Product ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Weight: " + weight + " kg");
    }

    @Override
    public double calculateDiscount(double percentage) {
        return getPrice() * (percentage / 100);
    }

    @Override
    public double calculateShippingCost() {
        return weight * 2;
    }
    @Override
    public String generateTrackingNumber(){
        return "Track" + getId();
    }

    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Weight: " + weight + " kg");
    }
}
