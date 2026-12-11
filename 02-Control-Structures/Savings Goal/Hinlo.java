import java.util.Scanner;

public class Hinlo{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter the item name: ");
        String itemName = scanner.nextLine();
        
        System.out.print("Enter the price of the item: ");
        double price = scanner.nextDouble();
        
        System.out.print("Enter the amount saved each week: ");
        double weeklySavings = scanner.nextDouble();
        
    }
}