import java.io.*;
import java.util.*;
public class SupermarketApp {
    public static void main(String[] args) throws Exception {
        Supermarket supermarket = new Supermarket();
        try {
            Scanner file = new Scanner(new File("inventory.txt"));
            while (file.hasNextLine()){
                String item = file.nextLine();
                String[] info = item.split(" ");
                String barcode = info[0];
                String productName = info[1];
                double price = Double.parseDouble(info[2]);
                int numberRemaining = Integer.parseInt(info[3]);
                String extra = info[4];
                if (barcode.startsWith("0")){
                    supermarket.addProductToInventory(new Produce(barcode, productName, price, numberRemaining, extra));
                }
                if (barcode.startsWith("1")){
                    supermarket.addProductToInventory(new Bakery(barcode, productName, price, numberRemaining, extra));
                }
                if (barcode.startsWith("2")){
                    supermarket.addProductToInventory(new Dairy(barcode, productName, price, numberRemaining, extra));
                }
                if (barcode.startsWith("3")){
                    supermarket.addProductToInventory(new CannedGoods(barcode, productName, price, numberRemaining, extra));
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("File not found. Double check that inventory.txt exists.");
            return;
        }
        System.out.println("Welcome!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your name/the name of the customer you are shopping for.");
        String name = sc.nextLine();
        Customer customer = new Customer(name);
        supermarket.addCustomer(customer);
        System.out.println("Thank you for shopping with us today, " + name + ".\n Your Customer ID is: " + customer.getCustomerID());
        supermarket.simulateCustomerShopping(customer);
        System.out.println("Thank you!");
    }
}
