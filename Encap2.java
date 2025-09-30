import java.util.Scanner;
class Book{
    private String title;
    private String author;
    private double price;
     double totalprice;
    public void settitle(String title){
        this.title=title;
    }
    public String gettitle(){
        return title;
    }
    public void setauthor(String author){
        this.author=author;
    }
    public String getauthor(){
        return author;
    }
    public void setprice(double price){
        this.price=price;
    }
    public double getprice(){
        return price;
    }
    public void applydiscount(double discount)
    {
        totalprice=price-price*(discount/100);
    }
}
public class Encap2 {
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        Book B=new Book();
        System.out.print("enter the title of the book:");
        String title=s.next();
        B.settitle(title);
        System.out.print("\nenter the author of the book:");
        String author=s.next();
        B.setauthor(author);
        System.out.print("\nenter the price of the book:");
        double price=s.nextDouble();
        B.setprice(price);
        String title2=B.gettitle();
        String author2=B.getauthor();
        double price2=B.getprice();
        System.out.println("Title :\t"+title2);
        System.out.println("Author :\t"+author2);
        System.out.println("price :\t"+price2);
        System.out.print("enter the discount:");
        double discount=s.nextDouble();
        B.applydiscount(discount);
        System.out.println("\ntotal price:\t"+B.totalprice);


    }
}
