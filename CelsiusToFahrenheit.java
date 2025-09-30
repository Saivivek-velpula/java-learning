import java.util.Scanner;
public class CelsiusToFahrenheit {
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the Temperature in Centigrade");
        int C = input.nextInt();
        int F = (C* 0.555555)+32;
        System.out.println("Fahrenheit ="+F);
    }
    
}
