
import java.util.ArrayList;

public class Operators {
    public static void main(String[] args) {
        System.out.println('a'+ 'b');  //character
        System.out.println("a" + "b");  //string
        System.out.println((char)('a' + 3));

        System.out.println("a" + 1);
        //this is same as after a few steps "a" + "1"
        //integer will be converted to Integer that will call toStrintg()
        
        System.out.println("Piyush" + new ArrayList<>());
        System.out.println("Piyush" + new Integer(56));

        System.out.println(new Integer(56) + "" + new ArrayList<>());
        
    }
}
