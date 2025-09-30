import java.util.Scanner;
public class String1 {
    
    public static void main(String[] args) {
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the string name");
        String str = scan.nextLine();
        // Print the original string.
        System.out.println("Original String = " + str);

        // Get the character at positions 0 and 10.
        int index1 = str.charAt(0); // Get the ASCII value of the character at position 0.
        int index2 = str.charAt(10); // Get the ASCII value of the character at position 10.

        // Print out the results.
        System.out.println("The character at position 0 is " +(char)index1); // Print the character at position 0 by converting ASCII value to char.
        System.out.println("The character at position 10 is " +(char)index2); // Print the character at position 10 by converting ASCII value to char.
    }

}
