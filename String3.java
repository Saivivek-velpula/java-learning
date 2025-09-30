import java.util.Scanner;

public class String3 {
    public static void main(String[] args) {
        // Create a Scanner object for input
        Scanner scanner = new Scanner(System.in);

        // Prompt user for input
        System.out.println("Enter a string in lowercase:");

        // Read the input string
        String lowercaseString1 = scanner.nextLine();

        // Convert the string to uppercase
        String uppercaseString1 = lowercaseString1.toUpperCase();

        // Display the result
        System.out.println("The string in uppercase is:");
        System.out.println(uppercaseString1);

    
            // Prompt user for input
            System.out.println("Enter a string in uppercase:");
    
            // Read the input string
            String uppercaseString2 = scanner.nextLine();
    
            // Convert the string to lowercase
            String lowercaseString2= uppercaseString2.toLowerCase();
    
            // Display the result
            System.out.println("The string in uppercase is:");
            System.out.println(lowercaseString2);
    
            // Close the scanner
            scanner.close();
        

    }
}
