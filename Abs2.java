import java.util.Scanner;
abstract class Admission{
    private String name;
    private int hallticketno;
    private int marks;
    Admission(String name,int hallticketno,int marks){
        this.name=name;
        this.hallticketno=hallticketno;
        this.marks=marks;
    }
    void sections(){
        if (marks >=900 && marks<=999){
            System.out.println(name+" is eligible for CSE branch");
        }
        else if (marks>=800 && marks<=899){
            System.out.println(name+" is eligible for IT branch");
        }
        else{
            System.out.println(name+" is eligible for EEE,ECE,CIVIL,MECHANICAL Engineering");
        }
    }
}
class Student extends Admission{
    Student(String name,int hallticketno,int marks){
        super(name,hallticketno,marks);
    }

}
public class Abs2 {
  public static void main(String args[]){
    Scanner scan=new Scanner(System.in);
    System.out.println("enter the name of the student :");
    String name1 = scan.nextLine();
    System.out.println("enter the 12th hallticket number:");
    int number1 = scan.nextInt();
    System.out.println("enter the 12th marks:");
    int marks1= scan.nextInt();
    Student s1=new Student(name1,number1,marks1);
    s1.sections();
    System.out.println("enter the name of the student :");
    String name2 = scan.next();
    System.out.println("enter the 12th hallticket number:");
    int number2 = scan.nextInt();
    System.out.println("enter the 12th marks:");
    int marks2= scan.nextInt();
    Student s2=new Student(name2,number2,marks2);
    s2.sections();
  }  
}
