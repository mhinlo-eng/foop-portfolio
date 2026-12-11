import java.util.Scanner; 

public class Hinlo{
    public static void main(String[]args){
        Scanner input = new Scanner(System.in);
        
        String name = scanner.nextLine();
        double weightKg = scanner.nextDouble();
        double heightCm = scanner.nextDouble();
        double heightM = heightCm / 100.0;
        double bmi = weightKg / (heightM * heightM);
        boolean isNormal = bmi >= 18.5 && bmi <= 24.9;
        System.out.printf("Output");
        System.out.printf("Name: " + name);
        System.out.printf("Weight: %.2f kg%n", weightKg);
        System.out.printf("Height: %.2f m%n", heightM);
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.printf("Normal BMI: " + isNormal);
        
        
        
    }
}