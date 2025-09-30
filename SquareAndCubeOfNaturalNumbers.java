import java.util.Scanner;

public class SquareAndCubeOfNaturalNumbers {
    public static void main(String args[])
    {
        Scanner s = new Scanner(System.in);
        System.out.print("enter the n value : ");
        int n = s.nextInt();
        int i=1;
        System.out.print("---------------------------------------------------\n");
        do
        {
            
            System.out.printf("| \t %d \t | \t %d \t | \t %d \t |\n",i,i*i,i*i*i);
            i++;
        }while(i<=n);
        System.out.print("----------------------------------------------------\n");
    }
    
}
