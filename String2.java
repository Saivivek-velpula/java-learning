import java.util.Scanner;
public class String2 {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            System.out.println("enter the 1st string to concatenate");
            String str1 = scan.next();
            System.out.println("enter the 2nd string to concatenate");
            String str2 = scan.next();
            
            // Print the first string.
            System.out.println("String 1: " + str1);
            // Print the second string.
            System.out.println("String 2: " + str2); 
           
            // Concatenate the two strings together and store the result in str3.
            String str3 = str1.concat(str2);
    
            // Display the newly concatenated string.
            System.out.println("The concatenated string: " + str3);
        }
    
}
