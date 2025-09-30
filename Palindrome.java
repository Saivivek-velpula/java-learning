import java.util.Arrays;
import java.util.Scanner;
public class Palindrome {
    public static void main(String args[]){
        Scanner scan=new Scanner(System.in);
        System.out.println("enter the name");
        String str = scan.nextLine();
        char[] originalArray = str.toCharArray();
        char[] reversedArray = new char[originalArray.length];
        
        // Reverse the array
        for (int i = 0; i < originalArray.length; i++) {
            reversedArray[i] = originalArray[originalArray.length - 1 - i];
        }
        
        // Check if the original array and reversed array are the same
        if (Arrays.equals(originalArray, reversedArray)) {
            System.out.println("The entered string is a palindrome.");
        } else {
            System.out.println("The entered string is not a palindrome.");
        }

    }    
}
