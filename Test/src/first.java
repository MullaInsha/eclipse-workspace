
import java.util.Scanner;

public class first {
    public static void main(String[] args) {
        
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = scanner.nextLine();

        System.out.print("Enter an integer: ");
        int integer = scanner.nextInt();

        System.out.print("Enter a float: ");
        float flt = scanner.nextFloat();

        System.out.print("Enter a double: ");
        double dbl = scanner.nextDouble();

        System.out.print("Enter a boolean: ");
        boolean bool = scanner.nextBoolean();

        System.out.println("You entered the string: " + str);
        System.out.println("You entered the integer: " + integer);
        System.out.println("You entered the float: " + flt);
        System.out.println("You entered the double: " + dbl);
        System.out.println("You entered the boolean: " + bool);

        scanner.close();
    }
}