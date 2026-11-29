import java.util.Scanner;

public class tempCalculator {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double tamp;
        double newTamp;
        String Unit;

        System.out.print("Enter the tamperature: ");
        tamp = scanner.nextDouble();

        System.out.print("Convert to Celsius or Fahrenheit (C or F): ");
        Unit = scanner.next().toUpperCase();

        newTamp = (Unit.equals("C")) ? (tamp - 32) * 5 / 9 : (tamp * 5 / 9) + 32;

        System.out.println("------------------");
        System.out.print("Result: " + newTamp);

        scanner.close();
    }
}
