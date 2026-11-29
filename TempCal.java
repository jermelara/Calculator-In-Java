import java.util.Scanner;

public class TempCal {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        double temp;
        double newtemp;
        String unit;


        System.out.print("Enter the temperature: ");
        temp = scanner.nextDouble();
        System.out.print("Convert to Celsius or Fahrenhiet? (C or F): ");
        unit = scanner.next().toUpperCase();

        // (condition) ? true : false
        newtemp = (unit.equals("C")) ? (temp - 32) * 5 / 9  : (temp * 5 / 9) + 32; 


        System.out.println("--------------------");
        
        // System.out.println("Result: " + newtemp);
        // use pritf to get shorter number after "."
        System.out.printf("Result:%.1f ", newtemp);

        
        scanner.close();
    }
}
