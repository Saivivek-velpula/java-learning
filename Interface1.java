interface AreaPerimeter
{
    public double area();
    public double perimeter();
}
class Square implements AreaPerimeter{
    private double a;
    Square(double a){
        this.a=a;
    }
    public double area(){
        return a*a;
    }
    public double perimeter(){
        return 4*a;
    }
}
class Rectangle implements AreaPerimeter {
    private double L;
    private double B;
    Rectangle(double L,double B){
        this.L=L;
        this.B=B;
    }
    public double area(){
        return L*B;
    }
    public double perimeter(){
        return 2*(L+B);
    }
}
class Circle implements AreaPerimeter {
    private double r;
         
    Circle(double r){
        this.r=r;
    }
    public double area(){
        return 3.14*r;
    }
    public double perimeter(){
        return 2*3.14*r;
    }
}
public class Interface1 {
    public static void main(String args[]){
       Square S=new Square(40);
       Rectangle R=new Rectangle(20,30);
       Circle C=new Circle(50);
       System.out.println("area of square ="+S.area());
       System.out.println("perimeter of square ="+S.perimeter());
       System.out.println("area of Rectangle ="+R.area());
       System.out.println("perimeter of Rectangle ="+R.perimeter());
       System.out.println("area of Circle ="+C.area());
       System.out.println("perimeter of Circle ="+C.perimeter());
    }
}
