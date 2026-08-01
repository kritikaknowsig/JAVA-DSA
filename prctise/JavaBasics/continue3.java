import java.util.*;
public class continue3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        do {
            System.out.println(" Enter your number:");
            int i = sc.nextInt();
            if (i % 10 == 0){
                continue;
            }
            System.out.print("your number was: " + i );
        }
        while(true);
        
    }
}
