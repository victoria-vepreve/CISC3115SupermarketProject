public class Dairy extends Product{
    private int expirationDate;
    public Dairy(String barcode, String productName, double price, int numberRemaining, String expirationDate){
        super(barcode, productName, price, numberRemaining);
        this.expirationDate = Integer.parseInt(expirationDate);
    }
    @Override
    public String toString(){
        return super.toString() + "\nExpiration Date: " + expirationDate;
    }
}
