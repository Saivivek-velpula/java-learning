import java.util.Scanner;
public class SumOfDigits
{
    public static void main(String arfs[])
    {
        Scanner scan = new Scanner(System.in);
        int sum=0;
        System.out.print("enter the number : ");
        int number = scan.nextInt();
        while(number!=0)
        {
            sum = sum+(number%10);
            number = number/10;
        }
        System.out.print("the sum of digits = "+sum);
    }
}