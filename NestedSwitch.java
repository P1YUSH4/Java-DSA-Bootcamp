
import java.util.Scanner;

public class NestedSwitch {
    private static final int Management = 0;
    private static final int IT = 0;

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int empID= in.nextInt();
        String department = in.next();

        switch(empID) {
            case 1:
                System.out.println("Piyush Satpathy");
                break;
                case 2:
                    System.out.println("Rocky");
                    break;
                    case 3:
                    switch(department) {
                        case "IT" -> System.out.println("IT Department");
                        case "Management" -> System.out.println("management Department");
                            default -> System.out.println("No department");
                            
                    }

                    default:
                    System.out.println("enter correct value");
                        
        }
            
    }
}
