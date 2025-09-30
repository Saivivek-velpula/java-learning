import java.util.Scanner;
public class Investment {
    public static void main(String args[])
    {
        Scanner input= new Scanner(System.in);
        System.out.print("enter the investment value :");
        float initial_value = input.nextFloat();
        System.out.print("enter the rate of interest :");
        float ROI = input.nextFloat();
        System.out.print("enter the number of years for which investment has to be done : ");
        float years = input.nextFloat();
        System.out.println("_________________________");
        System.out.println("YEAR\t | \tVALUE");
        System.out.println("_________________________");
        int i=1;
        float future_value = initial_value;
        while(i<=years)
        {
            future_value = future_value*(1+ROI/100);
                System.out.println(i+"\t | \t"+future_value);
                i++;
        }
        System.out.println("_________________________");

    }
    
}
