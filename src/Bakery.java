public class Bakery extends Product{
    private boolean hasGluten;
    public Bakery(String barcode, String productName, double price, int numberRemaining, String hasGluten){
        super(barcode, productName, price, numberRemaining);
        if (hasGluten.equals("Gluten")){
            this.hasGluten = true;
        }
        else if (hasGluten.equals("NoGluten")){
            this.hasGluten = false;
        }
    }
    @Override
    public String toString(){
        return super.toString() + "\nHas Gluten?: " + hasGluten;
    }
}
