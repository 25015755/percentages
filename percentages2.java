
import java.util.Scanner;

public class percentages2 {

    public static void main(String[] args) {
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Enter first double value: ");
            double num1 = input.nextDouble();
            
            System.out.println("Enter second double value: ");
            double num2 = input.nextDouble();
            
            computepercent(num1, num2);
            computepercent(num2, num1);
        }
    }

    public static void computepercent(double a, double b) {
        double percentage = (a / b) * 100;
        System.out.println(a + " is " + percentage + " percent of " + b);
    }
}
