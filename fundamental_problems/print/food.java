package fundamental_problems.print;
import java.util.*;
public class food {
    public static void main(String[] args) {
        System.out.println("Enter");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        switch (num){
            case 1: System.out.println("samosa");
                
                break;

             case 2 : System.out.println("momos");
        
             break;
             case 3: System.out.println("burger");
                
                break;
           
                default: System.out.println(" this food is not available");
        }
        

    }
}