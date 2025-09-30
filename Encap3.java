import java.util.Scanner;
class Mobile{
    private String brand;
    private String model;
    private int storage;
    int totalstorage;
    public void setbrand(String brand){
        this.brand=brand;
    }
    public String getbrand(){
        return brand;
    }
    public void setmodel(String model){
        this.model=model;
    }
    public String getmodel(){
        return model;
    }
    public void setstorage(int storage){
        this.storage=storage;
    }
    public int getstorage(){
        return storage;
    }
    public void additionalstorage(int addstorage)
    {
        totalstorage=storage+addstorage;
    }
}
public class Encap3 {
    public static void main(String args[])
    {
        Scanner s=new Scanner(System.in);
        Mobile M=new Mobile();
        System.out.print("enter the brand of phone:");
        String brand=s.next();
        M.setbrand(brand);
        System.out.print("\nenter the model of phone:");
        String model=s.next();
        M.setmodel(model);
        System.out.print("\nenter the storage capacity of phone:");
        int storage=s.nextInt();
        M.setstorage(storage);
        String brand2=M.getbrand();
        String model2=M.getmodel();
        int storage2=M.getstorage();
        System.out.println("Title :\t"+brand2);
        System.out.println("Author :\t"+model2);
        System.out.println("storage :\t"+storage2);
        System.out.print("enter the additional storage:");
        int addstorage=s.nextInt();
        M.additionalstorage(addstorage);
        System.out.println("\ntotal storage:\t"+M.totalstorage);


    }
}
