import java.util.Scanner;
class Testoutput
{
    
    String itemname;
    float MRP;
    static int count=0;
    static float result=0;
    Testoutput(String itemname,float MRP)
    {
       this.itemname=itemname;
       this.MRP=MRP;
        
        count++;
        result = result+MRP;

    }
    void display()
    {
        
        System.out.printf("%-20s%f%n", itemname, MRP);
   
    }
    static void total()
    {
        System.out.println("---------------------------------");
        System.out.println("total items             :"+count);
        System.out.println("toala amount            :"+result);
    }
}
public class OutputFormatting {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter item name and MRP :");
        Testoutput op1 = new Testoutput(scan.next(),scan.nextFloat());
        
        Testoutput op2 = new Testoutput(scan.next(),scan.nextFloat());
        
        Testoutput op3 = new Testoutput(scan.next(),scan.nextFloat());
        System.out.println("_____________________________");
        System.out.println("items               MRP");
        System.out.println("_____________________________");
        op1.display();
        op2.display();
        op3.display();
        
        Testoutput.total();
    }
}