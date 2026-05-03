public class Invoice implements Payable{
    public String productName;
    public int quantity, pricePerItem;

    public Invoice(String productName, int quantity, int pricePerItem) {
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public double getPayableAmount(){
        return quantity * pricePerItem;
    }

    public void display(){
        System.out.println("Product: " + productName + " | " + quantity + " | " + pricePerItem);
    }
}