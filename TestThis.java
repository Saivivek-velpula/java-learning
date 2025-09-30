class Thisdemo
{
    String bikename;
    int bikenumber;
    float bikecost;
    Thisdemo(String bikename,int bikenumber,float bikecost)
    {
        this.bikename  = bikename;
        this.bikenumber = bikenumber;
        this.bikecost = bikecost; 
    }
    void display()
    {
        System.out.println("bikename :"+bikename);
        System.out.println("bikenumber :"+bikenumber);
        System.out.println("bikecost : "+bikecost);
    }

}
public class TestThis {
    public static void main(String args[])
    {
        Thisdemo T1 = new Thisdemo("Kawasaki Ninja",300,343000);
        Thisdemo T2 = new Thisdemo(" royal Enfield ",350,149900 );
        T1.display();
        T2.display();
    }
    
}
