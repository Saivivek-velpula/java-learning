class Employee{
    private String name;
    private String role;

    public Employee(String name,String role)
    {
        this.name=name;
        this.role=role;
    }
    public String getname()
    {
        return name;
    }
    public String getrole()
    {
        return role;
    }
    public double calculatesalary()
    {
        return 0.0;
    }
}
class Manager extends Employee
{
    private double salary;
    private double bonus;

    public Manager(String name,double salary,double bonus)
    {
        super(name,"Manager");
        this.salary=salary;
        this.bonus=bonus;
    }
    public double calculatesalary()
    {
        return salary+bonus;
    }
}

class Programmer extends Employee
{
    private double salary;
    private double bonus;
    Programmer(String name,double salary,double bonus)
    {
        super(name,"Programmer");
        this.salary=salary;
        this.bonus=bonus; 
    }
    public double calculatesalary()
    {
        return salary+bonus;
    }
}



public class Poly {
    public static void main(String args[])
    {
        Employee obj1 = new Manager("Sai",50000,1500);
        Employee obj2 = new Programmer("Vivek",30000,1000);
        System.out.println("name:"+ obj1.getname() +"\nRole:"+ obj1.getrole() +"salary:"+obj1.calculatesalary());
    }
    
}
