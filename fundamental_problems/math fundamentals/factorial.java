import java.util.*;
public class factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER A NUMBER:");
        int n = sc.nextInt();
        int Factorial = 1;

        for(int i = 1; i<=n; i++){
            Factorial = Factorial * i;
            
        }
        System.out.println(Factorial);
    }
    
}
