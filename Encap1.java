import java.util.Scanner;
class Person
{
    private String name;
    private int age;
    private String country;
    public void setname(String name)
    {
        this.name=name;
    } 
    public String getname(){
        return name;
    }
    public void setage(int age){
        this.age=age;
    }
    public int getage(){
        return age;
    }
   public void setcountry(String country){
       this.country=country;
   }
   public String getcountry(){
       return country;
   }
}
public class Encap1 {
    public static void main(String args[])
    {
        Scanner scan = new Scanner(System.in);
        Person obj = new Person();
        System.out.println("enter the person name :");
        String name = scan.next();
        System.out.println("enter the age:");
        int age = scan.nextInt();
        System.out.println("enter the country:");
        String country = scan.next();
        obj.setname(name);
        obj.setage(age);
        obj.setcountry(country);
         String name2=obj.getname();
         int age2=obj.getage();
        String country2=obj.getcountry();
        System.out.println("name:\t"+name2);
        System.out.println("age:\t"+age2);
        System.out.println("country:\t"+country2);
    }
}
