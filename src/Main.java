import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter the decimal number you want to convert: ");
        int number = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter the target base (2, 3, 4, 5, 6, 8, 9, 10, 16): ");
        int base = Integer.parseInt(scanner.nextLine());

        String result = Integer.toString(number, base).toUpperCase();

        System.out.println("Your number " + number + " in base " + base + " is: " + result);
    }
}