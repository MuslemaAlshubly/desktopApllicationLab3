package qa.udst.ecommerce.model;

public class DigitalProduct extends BaseProduct {
    private String downloadLink;
    private double fileSize;

    public DigitalProduct(int id, String name, double price, String downloadLink, double fileSize) {
        super(id, name, price, ProductCategory.DIGITAL);
        this.downloadLink = downloadLink;
        this.fileSize = fileSize;
    }

    public String getDownloadLink() {
        return downloadLink;
    }

    public void setDownloadLink(String downloadLink) {
        this.downloadLink = downloadLink;
    }

    public double getFileSize() {
        return fileSize;
    }

    public void setFileSize(double fileSize) {
        this.fileSize = fileSize;
    }

    @Override
    public void displayInfo() {
        System.out.println("Digital Product ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Price: $" + getPrice());
        System.out.println("Download Link: " + downloadLink);
        System.out.println("File Size: " + fileSize + " MB");
    }

    @Override
    public double calculateDiscount(double percentage){
        return getPrice() * (percentage / 100);
    }

    @Override
    public void displayDetails(){
        super.displayDetails();
        System.out.println("Download Link: " + downloadLink);
        System.out.println("File Size: " + fileSize + " MB");
    }
}
