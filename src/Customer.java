import java.util.*;
public class Customer {
    private String customerName;
    private int customerID;
    private ArrayList<Product> shoppingCart;
    public Customer(String name){
        this.customerName = name;
        customerID = (int) (Math.random() * (9999 - 1000 + 1) + 1000);
        this.shoppingCart = new ArrayList<Product>();
    }
    public String getCustomerName(){
        return customerName;
    }
    public void setCustomerName(String customerName){
        this.customerName = customerName;
    }
    public int getCustomerID(){
        return customerID;
    }
    public void setCustomerID(int customerID){
        this.customerID = customerID;
    }
    public void addToCart(Product product){
        shoppingCart.add(product);
    }
    public void removeFromCart(Product product){
        if(shoppingCart.remove(product)){
            System.out.println("Product removed.");
        }
        else{
            System.out.println("No such product in cart.");
        }
    }
    public void viewCart(){
        System.out.println("Your Cart");
        if (shoppingCart.isEmpty()){
            System.out.println("No items found in cart!");
        }
        else{
            for(Product product: shoppingCart){
                System.out.println("+" + product.getProductName() + ": $" + String.format("%.2f", product.getPrice()));
            }
        }
    }
    public void checkout(CashRegister register){
        if (shoppingCart.isEmpty()){
            System.out.println("Cart is empty.");
            return;
        }
        register.processSale(shoppingCart);
        shoppingCart.clear();
    }
}
