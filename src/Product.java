public abstract class Product{
    private String barcode, productName;
    private double price;
    private int quantity;
    public Product(String barcode, String productName, double price, int quantity){
        this.barcode = barcode;
        this.productName = productName;
        this.price = price;
        this.quantity = quantity;
    }
    public double getPrice(){
        return price;
    }
    public void setPrice(double price){
        this.price = price;
    }
    public String getProductName(){
        return productName;
    }
    public void setProductName(String productName){
        this.productName = productName;
    }
    public String getBarcode(){
        return barcode;
    }
    public void setBarcode(String barcode){
        this.barcode = barcode;
    }
    public int getQuantity(){
        return quantity;
    }
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    @Override
    public String toString(){
        return "\nBarcode: " + barcode + "\nProduct Name: " + productName + "\nPrice: $" + String.format("%.2f", price);
    }
    public void applyDiscount(double discountPercentage){
        price = price - (price * (discountPercentage/ 100.00));
    }
}