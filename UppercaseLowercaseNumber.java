import java.util.Scanner;
public class UppercaseLowercaseNumber {
    public static void main(String[] args)
    {
        Scanner scan = new Scanner(System.in);
        int lower = 0, upper = 0, number = 0;
       char ch;
       System.out.print("enter  any character :");
      
             ch = scan.next().charAt(0);
              System.out.print("enter '*' to stop reading input\n");
        do{
            
            if(ch>='A' && ch<='Z')
            {
                upper++;
            }
            else if(ch>='a' && ch<='z')
            {
                lower++;
            }
            else
            {
                number++;
            }
            System.out.print("enter  another character :");
             ch = scan.next().charAt(0);

        } while(ch!='*');
        System.out.println("total count of upper case characters entered = "+upper);
        System.out.println("total count of lower case characters entered = "+lower);
        System.out.println("total cout of numbers entered = "+number);
    }
}

