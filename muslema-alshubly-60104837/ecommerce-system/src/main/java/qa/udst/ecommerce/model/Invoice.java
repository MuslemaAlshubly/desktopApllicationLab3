package qa.udst.ecommerce.model;

import java.util.Date;

public class Invoice {
    int invoiceId;
    Order order;
    Date date;
    
    public Invoice(int invoiceId, Order order) {
        this.invoiceId = invoiceId;
        this.order = order;
        this.date = new Date();
    }


    public void generateInvoice(){
        this.date = new Date();
        System.out.println("Invoice generated for Order ID: " + order.getOrderId());
    }


    public void displayInvoice(){
        System.out.println("Invoice ID: " + invoiceId);
        System.out.println("Invoice Date: " + date);
        System.out.println("Order Details:");
        order.displayOrder(); 
        System.out.println("------------------------");
    }






    public int getInvoiceId() {
        return invoiceId;
    }
    public void setInvoiceId(int invoiceId) {
        this.invoiceId = invoiceId;
    }
    public Order getOrder() {
        return order;
    }
    public void setOrder(Order order) {
        this.order = order;
    }
    public Date getDate() {
        return date;
    }
    public void setDate(Date date) {
        this.date = date;
    }

    

}
