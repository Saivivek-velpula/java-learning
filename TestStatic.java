import java.util.Scanner;
class Staticdemo
{
    int rollno;
    String name;
    static String branch ="IT";
    Staticdemo(int r,String n)
    {
        rollno = r;
        name = n;
    }
    void display()
    {
        System.out.println(" "+rollno+" "+name+" "+branch);
    }

}
public class TestStatic {
    public static void main(String args[])
    {
       System.out.println(" static keyword  without changing the branch name:");
        Staticdemo S1 = new Staticdemo(123,"sai");
        Staticdemo S2 = new Staticdemo(456,"vivek");
        S1.display();
        S2.display();
        System.out.println(" static keyword with changing the branch name:");
        S1.display();
        Staticdemo.branch = "CSE";
        S2.display();

    }
}
