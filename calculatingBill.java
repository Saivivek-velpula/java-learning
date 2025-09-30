import java.util.Scanner;
public class calculatingBill {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("enter the quantity of item sold :");
        float quantity_of_item = scan.nextFloat();
        System.out.print("enter the value of item         :");
        float value_of_item = scan.nextFloat(); 
        System.out.print("enter the discount percentage   :");
        float discount = scan.nextFloat();
        System.out.print("enter the tax                   :");
        float tax = scan.nextFloat();

        float amount = quantity_of_item*value_of_item;
        discount = (amount*discount)/100;
        float sub_amount = amount-discount;
        tax = (sub_amount*tax)/100;
        float total = sub_amount+tax;

        System.out.print("**************BILL***************\n");
        System.out.print("quantity sold                     :"+quantity_of_item+"\n");
        System.out.print("price per item                    :"+value_of_item+"\n");
        System.out.print("Amount                            :"+amount+"\n");
        System.out.print("discounted total                  :"+sub_amount+"\n");
        System.out.print("tax                               :"+tax+"\n");
        System.out.print("---------------------------------\n");
        System.out.print("TOTAL AMOUNT                      :"+total+"\n");
        System.out.print("---------------------------------\n");
    }
    
}
