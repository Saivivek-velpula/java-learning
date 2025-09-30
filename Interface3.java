interface Playable{
    void sport();
}
class Volleyball implements Playable{
   public  void sport(){
        System.out.println("Volleyball is Playable sport");
    }
}
class FootBall implements Playable{
   public  void sport(){
    System.out.println("FootBall is Playable sport");
   }
}
class Cricket implements Playable{
    public void sport(){
        System.out.println("Cricket is Playable sport");
    }
}
public class Interface3 {
    public static void main(String args[]){
        Volleyball V=new Volleyball();
        FootBall F=new FootBall();
        Cricket C=new Cricket();
        V.sport();
        F.sport();
        C.sport();
    }
}
