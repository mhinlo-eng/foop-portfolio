import java.util.Scanner;

public class Hinlo{
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        
        String name = scanner.nextLine();
        double grade = scanner.nextDouble();
        
        System.out.println("Name: + name");
        System.out.println("Garde: + grade");
    }
}