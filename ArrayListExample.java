import java.util.ArrayList;
import java.util.Scanner;

public class ArrayListExample {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>(10);
        
        //list.add(67);
       // list.add(68);
        //list.add(69);
        //list.add(70);
       // list.add(76);
       // list.add(90);

       // System.out.println(list.contains(90));

       // list.set(0, 99);

       // list.remove(2);

        //input
        for(int i = 0; i < 5; i++) {
          list.add(in.nextInt());
        }

        //get iteam at any index
        for(int i = 0; i < 5; i++) {
            System.out.println(list.get(i));
        }
        


        System.out.println(list);
    }
}
