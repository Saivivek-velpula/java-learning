import java.util.Scanner;
class Car
{
    int carid;
    String cartype;
    float rent;
    public void getcar()
    {
        Scanner scan = new Scanner(System.in);
        System.out.println("enter the car id");
        carid = scan.nextInt();
        System.out.println("enter the car type");
        cartype = scan.next();
    }
    public float getrent()
    {
        if(cartype.equals("Small"))
        {
            rent=1000;
        }
        if (cartype.equals("Van"))
        {
            rent=800;
        }
        if(cartype.equals("SUV"))
        {
            rent=2500;
        }
        return rent;
    }
    public void showcar()
    {
        System.out.println("car ID : "+carid);
        System.out.println("car type : "+cartype);
        System.out.println("car rent :"+rent);
    }
}
public class CarRental {
    public static void main(String args[])
    {
        Car obj = new Car();
        obj.getcar();
        obj.getrent();
        obj.showcar();
    }
    
}
