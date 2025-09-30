import java.util.Scanner;
class Method {
    int length=10,breadth =20;
    int area()
    {
        return length*breadth;
    }
    int area (int a ,int b){
        return a*b;
    }
}

public class MethodOverloading {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        Method ob = new Method();
        int r1=ob.area();
        System.out.println("printing area of rectangle without using any parameters");
        System.out.println("length="+ob.length+"\tbreadth"+ob.breadth);
    System.out.println("the area of rectangle:"+r1);
    System.out.println("enter the numbers");
    int r2= ob.area(scan.nextInt(),scan.nextInt());
    System.out.println("area of rectangle using parameters");
    System.out.println("area of rectangle ="+r2);
    }
}
