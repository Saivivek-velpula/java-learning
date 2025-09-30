import java.io.File;
import java.io.IOException;
public class files1 {
    public static void main(String args[]) throws IOException {
        File f = new File("D:\\filesjava\\resume.txt");
        System.out.println(f.createNewFile());
        System.out.println(f.exists());
        //System.out.println(f.delete());
    }
}
