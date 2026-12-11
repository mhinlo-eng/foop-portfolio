import java.util.Scanner;

public class Hinlo {
    public static void main (String [] args);
    Scanner scanner = new Scanner(System.in);
    
    
    String name = scanner.nextLine();
    char tyep = scanner.nextLine().char.At(0);
    int daysOverdue = scanner.nextInt();
    
    double ratePerDay;
    if (type == 'R') {
        ratePerDay = 20.00;
    } else if (type == 'F') {
        ratePerDay = 10.00;
    } else {
        ratePerday = 5.00;
    }
    
    double totalFine = daysOverdue*ratePerday;
    
    String status = (totalFine >= 100.00) ? "Suspended" : "Allowed"
    

    
}