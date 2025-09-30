import java.util.Scanner;

public class SalaryBonus {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the sex of an employee(m or f):");
        char ch = scan.next().charAt(0);
        System.out.print("enter the salary of the employee    :");
        float salary = scan.nextFloat();
        float bonus;
        if(ch == 'm')
        {
            bonus = (salary*5)/100;
        }
        else
        {
             bonus = (salary*10)/100;
        }
        if (salary <10000)
        {
            bonus = bonus +(salary*2)/100;
        }
        System.out.print("salary         :  "+salary+"\n");
        System.out.print("bonus          :  "+bonus+"\n");
        System.out.print("************************************\n");

        System.out.print("Total amount   :  "+(bonus+salary));
    }
    
}
