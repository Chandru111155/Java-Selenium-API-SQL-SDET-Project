package data;

public class Order {
    public int orderId;
    public String customerId;
    public String product;
    public String status;
    public String billingAddress;

    public Order(int orderId, String customerId, String product, String status, String billingAddress){
        this.orderId = orderId;
        this.customerId = customerId;
        this.product = product;
        this.status = status;
        this.billingAddress = billingAddress;
    }

    //Optional: A helper method to format the data for the file
    public String toRecordString(){
        return String.format("%d,%s,%s,%s,%s",
                orderId, customerId, product,
                status,billingAddress);
    }

}
