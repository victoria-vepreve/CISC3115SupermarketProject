public class CannedGoods extends Product{
    private int expirationDate;
    public CannedGoods(String barcode, String productName, double price, int numberRemaining, String expirationDate){
        super(barcode, productName, price, numberRemaining);
        this.expirationDate = Integer.parseInt(expirationDate);
    }
    @Override
    public String toString(){
        return super.toString() + "\nExpiration Date: " + expirationDate;
    }
}
