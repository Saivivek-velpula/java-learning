import java.util.Scanner;
public class calender {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        int i,j,startingday,no_of_days;
        System.out.print("enter the starting day of the week(1 to 7) : ");
        startingday = scan.nextInt();
        System.out.print("enter the number of days in that month : ");
        no_of_days = scan.nextInt();
        System.out.println("Sun\t  Mon\t Tue\t Wed\t Thurs\t Fri\t Sat");
        System.out.println("_______________________________________________________");
        for(i=0;i<startingday-1;i++)
        {
            System.out.print("\t");
        }
        for(j=1;j<=no_of_days;j++)
        {
            System.out.printf("%2d\t", j);
            if ((startingday + j - 1) % 7 == 0)
             { 
                System.out.println();
            }
        }
    }
}
