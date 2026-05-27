import java.util.ArrayList;

public class CashRegister{
    private double totalSales;
    
    public CashRegister(){
        totalSales = 0.0;
    }
    public void processSale(ArrayList<Product> cart){
        System.out.println("Receipt:");
        double total = 0.0;
        boolean discApplied = false;
        for (Product product: cart){
            if (!(discApplied)&&(product instanceof Dairy)){
                System.out.println("There is a 50% off sale on all dairy today.");
                product.applyDiscount(50.0);
                discApplied = true;
            }
            System.out.println(product.getProductName() + ": $" + String.format("%.2f", product.getPrice()));
            total+=product.getPrice();
        }
        System.out.println("YOUR TOTAL DUE IS: $" + String.format("%.2f", total));
        totalSales+= total;
    }
    public double getTotalSales(){
        return totalSales;
    }
}