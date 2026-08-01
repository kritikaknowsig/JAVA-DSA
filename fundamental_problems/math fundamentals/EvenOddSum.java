
import java.util.*;
public class EvenOddSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("ENTER YOUR NUMBER:");
        
        int Evensum = 0; int Oddsum = 0;
        while (true) {
            int num = sc.nextInt();
            if (num == 0){
                break;
            }
            if (num%2==0){
                Evensum += num;
            }
            else{
                Oddsum += num;
            }
        }
    System.out.println("Even sum is " + Evensum);
    System.out.println("Odd sum is "  + Oddsum);
    
        }
}
