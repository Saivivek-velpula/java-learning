class Employee
{
    private String name;
    private String address;
    private double salary;
    private String jobtitle;

   public Employee(String name,String address,double salary,String jobtitle)
    {
        this.name=name;
        this.address=address;
        this.salary=salary;
        this.jobtitle=jobtitle;
    }
    public String getname()
    {
        return name;
    }
    public String getaddress(){
        return address;
    }
    public double getsalary()
    {
        return salary;
    }
    public String getjobtitle(){
        return jobtitle;
    }


}
class Manager extends Employee
{
    public int noofsubordinates;    
    Manager(String name,String address,double salary,String jobtitle,int noofsubordinates)
    {
        super(name,address,salary,jobtitle);
        this.noofsubordinates=noofsubordinates;
    }
    public double CalculatingBonus(){
        return getsalary() *0.20;
    }
    public String generatingperformanceReports()
    {
        return "Performance report for"+getjobtitle()+" "+ getname()+":Excellent";
    }
    public String ManageProjects(){
        return getjobtitle()+ " "+getname()+" managing projects";
    }
}
class Developer extends Employee
{
    public String workingon;    
    Developer(String name,String address,double salary,String jobtitle,String workingon)
    {
        super(name,address,salary,jobtitle);
        this.workingon=workingon;
    }
    public double CalculatingBonus(){
        return getsalary() *0.20;
    }
    public String generatingperformanceReports()
    {
        return "Performance report for"+getjobtitle()+" "+ getname()+":Good";
    }
    public String ManageProjects(){
        return getjobtitle()+ " "+getname()+" writing code on "+workingon;
    }
}
class Programmer extends Employee
{
    public String workingon;    
    Programmer(String name,String address,double salary,String jobtitle,String workingon)
    {
        super(name,address,salary,jobtitle);
        this.workingon=workingon;
    }
    public double CalculatingBonus(){
        return getsalary() *0.20;
    }
    public String generatingperformanceReports()
    {
        return "Performance report for"+getjobtitle()+" "+ getname()+":Excellent";
    }
    public String ManageProjects(){
        return getjobtitle()+ " "+getname()+" writing code on "+workingon;
    }
}


public class Inheritance2 {
    public static void main(String args[])
    {
        Manager man =  new Manager("sai","AB124",70000,"Manager",5);
        Developer dev = new Developer("vivek","CD454",50000,"Developer","Java");
        Programmer pro = new Programmer("Tagur","EFG567",30000,"Programmer","Python");
       System.out.println("bonus for Manager:" +man.CalculatingBonus());
       System.out.println("bonus for Developer:" +dev.CalculatingBonus());
       System.out.println("bonus for programmer:" +pro.CalculatingBonus());
       System.out.println(man.generatingperformanceReports());
       System.out.println(dev.generatingperformanceReports());
       System.out.println(pro.generatingperformanceReports());
       System.out.println(man.ManageProjects());
       System.out.println(dev.ManageProjects());
       System.out.println(pro.ManageProjects());
        

    }
}

