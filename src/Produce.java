public class Produce extends Product{
    private boolean isOrganic;
    public Produce(String barcode, String productName, double price, int numberRemaining, String organic){
        super(barcode, productName, price, numberRemaining);
        if (organic.equals("Organic")){
            this.isOrganic = true;
        }
        else if (organic.equals("Normal")){
            this.isOrganic = false;
        }
    }
    @Override
    public String toString(){
        return super.toString() + "\nOrganic?: " + isOrganic;
    }
}