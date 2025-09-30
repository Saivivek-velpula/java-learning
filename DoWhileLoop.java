import java.util.Scanner;
public class DoWhileLoop
 {
    public static void main(String args[])
    {
        int choice;
        Scanner s = new Scanner(System.in);
        do
        {
             System.out.println("1.centigrade to fahrenheit conversion");
             System.out.println("2.student grades and percentage");
             System.out.println("3.leap year");
             System.out.println("4.vowel or not");
             System.out.println("enter to '0' exit the loop ");
            System.out.println("enter the choice");
            choice = s.nextInt();
        }while(choice!=0);
        
    }
    
}
