import java.util.Scanner;
public class loop
{
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        System.out.println("enter number of rows");
        int n=s.nextInt();
        for(int i=0;i<n;i++)
        {
            for(int j=0;j<=i;j++)
            {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    
}
