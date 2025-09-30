import java.util.Scanner;
abstract class parking{
    abstract void car();
    abstract void bike();
    abstract void truck();
    static int countcars=0;
    static int countbikes=0;
    static int counttrucks=0; 
    int Totalamount(){
        return countcars*100+countbikes*50+counttrucks*150;
     }
}
class Vehicles extends parking {
    public void car(){
        System.out.println("for car parking   :100 rupees");
        countcars++;
    }
    public void bike(){
        System.out.println("for bike parking  :50 rupees");
        countbikes++;
    }
    public void truck(){
        System.out.println("for truck parking :150 rupees");
        counttrucks++;
    }
}
public class Abs1 {
    public static void main(String args[]){
        Scanner scan =new Scanner(System.in);
        Vehicles v=new Vehicles();
       int choice;
       do{
        System.out.println("1.car");
        System.out.println("2.bike");
        System.out.println("3.turck");
        System.out.println("0. exit ");
        System.out.println("enter the choice ");
        choice = scan.nextInt();
        switch (choice){
            case 1: v.car();
                    break;
            case 2: v.bike();
                    break;
            case 3: v.truck();
                    break;
            case 0: System.out.println("exiting");
                    break;
            default: System.out.println("invalid choice");  
        }
       }while (choice !=0);
       System.out.println("end of the day");
       System.out.println("number of cars   :"+v.countcars);
       System.out.println("number of bikes  :"+v.countbikes);
       System.out.println("number of trucks :"+v.counttrucks);
       System.out.println("Total amount of the day:"+v.Totalamount()+" rupees");
    }
}
