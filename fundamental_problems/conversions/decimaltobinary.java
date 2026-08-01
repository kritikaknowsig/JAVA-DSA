package fundamental_problems.conversions;
import java.util.*;
public class decimaltobinary {
    public static int decimaltobin(int decnum){
        int power = 0;
        int binary = 0;
        while (decnum>0){
            int rem = decnum%2;
            binary = binary + (rem * (int)Math.pow(10, power));
            power++;
            decnum = decnum/2;

        }
        return binary;
    }


    public static void main (String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER YOUR DECIMAL NUMBER:");
        int DECIMALNUM = sc.nextInt();

        int result = decimaltobin(DECIMALNUM);
        System.out.println("Decimal of " +  DECIMALNUM + " is " + result );
    }
}
