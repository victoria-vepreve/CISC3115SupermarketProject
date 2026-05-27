import java.io.*;
import java.util.*;
public class Supermarket{
    private ArrayList<Product> inventory;
    private ArrayList<Customer> customers;
    private CashRegister register;

    public Supermarket(){
        this.inventory = new ArrayList<Product>();
        this.customers = new ArrayList<Customer>();
        this.register = new CashRegister();

    }
    public void  addProductToInventory(Product product){
        inventory.add(product);
    }
    public void removeProductFromInventory(Product product){
        inventory.remove(product);
        System.out.println("Product is no longer in in inventory.");
    }
    public void displayInventory(){
        System.out.println("Supermarket Inventory");
        for (Product product: inventory){
            System.out.println(product);
        }
    }
    public void addCustomer(Customer customer){
        customers.add(customer);
    }
    public Product findProduct(String barcode){
        for (Product product: inventory){
            if (product.getBarcode().equals(barcode)){
                return product;
            }
        }
        return null;
    }
    public void displayAisle(String barcodeStart){
        System.out.println("Items In Selected Aisle:");
        for (Product product: inventory){
            if (product.getBarcode().startsWith(barcodeStart)){
                System.out.println(product);
            }
        }
    }
    public void simulateCustomerShopping(Customer customer){
        Scanner sc = new Scanner(System.in);
        boolean shopping = true;
        while (shopping){
            System.out.println("Would you like to add an item, view cart, or head to checkout? (a/v/c)");
            String answ = sc.next();
            if (answ.equals("a")){
                System.out.println("Choose (enter the number of) an aisle to browse: \n1) Produce\n2) Bakery\n3) Dairy\n4) Canned Goods");
                String num = sc.next();
                if (num.equals("1")){
                    displayAisle("0");
                }
                else if (num.equals("2")){
                    displayAisle("1");
                }
                else if (num.equals("3")){
                    displayAisle("2");
                }
                else if (num.equals("4")){
                    displayAisle("3");
                }
                else{
                    System.out.println("Invalid aisle");
                    continue; 
                }
                System.out.println("Enter the barcode of your desired product.");
                String barcode = sc.next();
                Product chosen = findProduct(barcode);

                if (chosen != null){
                    customer.addToCart(chosen);
                }
                else{
                    System.out.println("Please double check your barcode.");
                }
            }
            else if (answ.equals("v")){
                customer.viewCart();
            }
            else if (answ.equals("c")){
                shopping = false;
                System.out.println("Heading to checkout.");
                customer.checkout(this.register);
            }
            else{
                System.out.println("Please enter a valid input.");
            }
        }
        sc.close();
    }
}