public class Comparison {
    public static void main(String[] args) {
        String a = "Piyush";
        String b = "Piyush";
        String c = a;
       // System.out.println(c == a);

        // ==
       // System.out.println(a == b);

        String name1 = new String("Piyush");
        String  name2 = new String("Piyush");

        //System.out.println(name1 == name2);

        System.out.println(name1.equals(name2)); // prints true if contents are equal

        System.out.println(name1.charAt(0)); // This prints the first character as a char
    }
}
