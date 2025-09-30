interface SectionA{
    public void TopperA();
}
interface SectionB extends SectionA{
   public void TopperB();
}
class A{
    void Toppers (){
        System.out.println("above 95% are the toppers");
    }
}
class B extends A implements SectionB{
   public void TopperA(){
        System.out.println("97% is Section A highest");
    }
    public void TopperB(){
        System.out.println("96% is Section B highest");
    }
}
class C extends B{
    public void passpercentage(){ 
    System.out.println("pass percentage of section A and B is 80%");
    }
}
public class Interface2 {
    public static void main(String args[]){
        C c1=new C();
        c1.Toppers();
        c1.TopperA();
        c1.TopperB();
        c1.passpercentage();
    }
}
