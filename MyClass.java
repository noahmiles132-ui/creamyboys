import java.util.*;

public class MyClass {
    static Scanner sc = new Scanner(System.in);
    
    public static int sum() {
        int num, sum = 0;  
        System.out.print("Enter a number (0 to stop): ");
        num = sc.nextInt();
        
        while (num != 0) {
            sum += num;
            System.out.print("Enter a number (0 to stop): ");  
            num = sc.nextInt();
        }
        
        return sum;
    }
    
    public static double purchase() {
        String itemName;
        int quantity;
        double price, totalPrice = 0;
        
        System.out.println("=== Purchase Calculator ===");
        
        while (totalPrice <= 500) {
            System.out.print("Enter item name: ");
            itemName = sc.next();
            
            System.out.print("Enter quantity: ");
            quantity = sc.nextInt();
            
            System.out.print("Enter price per item: $");
            price = sc.nextDouble();
            
            double itemTotal = quantity * price;
            totalPrice += itemTotal;
            
            if (totalPrice <= 500) {
                System.out.println("Added $" + String.format("%.2f", itemTotal) + " to cart");
                System.out.println("Current total: $" + String.format("%.2f", totalPrice));
                System.out.println();
            } else {
                System.out.println("Added $" + String.format("%.2f", itemTotal) + " to cart");
                System.out.println("Total exceeded $500!");
                break;
            }
        }
        
        System.out.println("\n=== FINAL PURCHASE AMOUNT ===");
        System.out.println("Final Amount: $" + String.format("%.2f", totalPrice));
        return totalPrice;
    }
    
    public static void main(String args[]) {
        System.out.println("=== Number Sum Calculator ===");
        int totalSum = sum();
        System.out.println("Sum of all numbers: " + totalSum);
        System.out.println();
        
        purchase();
    }
}
