import java.util.Scanner;

public class Hinlo{
    public static void main(String[] args){
    Scanner scanner = new Scanner(System.in);
    
    String name = scanner.nextLine();
    double weeklyAllowance = scanner.nextDouble();
    double dailyAllowance = weeklyAllowance / 5;
    
    System.out.println("Name: " + name);
    System.out.printf("Weekly Allowance: P%.2f\n", weeklyAllowance);
    System.out.printf("Daily Allowance: P%.2f\n" , dailyAllowance);
   }
   
}
