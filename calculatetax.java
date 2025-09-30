import java.util.Scanner;
public class calculatetax {
    public static void main(String args[])
    {
        Scanner input = new Scanner(System.in);
        System.out.println("enter the salary of employee :");
        float salary = input.nextFloat();
        float tax;
        if(salary < 150000)
        {
            System.out.print("no tax");
        }
        else if(salary > 150000 && salary < 300000)
        {
            tax = (salary*10)/100;
        } 
        else if(salary > 300000 && salary < 500000)
        {
            tax = (salary*20)/100;
        }
        else 
        {
            tax = (salary*30)/100;
        }
        System.out.print("tax :"+tax);
    }
    
}
