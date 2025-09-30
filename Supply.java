import java.util.Scanner;
class Food
{
    int code;
    String foodname;
    String sticker;
    String foodtype;
    public void FoodIn()
    {
        Scanner scan = new Scanner(System.in);
        System.out.print("entr the food code :");
        code = scan.nextInt();
        System.out.print("enter the food name :");
        foodname = scan.next();
        System.out.print("enter  sticker color :");
        sticker = scan.next();
    }
    public void gettype()
    {
        if(sticker.equals("Green"))
            foodtype = "Vegetarian";
        if(sticker.equals("Yellow"))
            foodtype = "Contains egg";
        if(sticker.equals("Red"))
            foodtype = "Non Vegetarian";
    }
    public void Foodout()
    {
        System.out.println("food code :"+code);
        System.out.println("food name :"+foodname);
        System.out.println("sticker color :"+sticker);
        System.out.println("food type :"+foodtype);
    }
}
public class Supply {
    public static void main(String args[])
    {
        Food F = new Food(); 
        F.FoodIn();
        F.gettype();
        F.Foodout();
    }
    
}
