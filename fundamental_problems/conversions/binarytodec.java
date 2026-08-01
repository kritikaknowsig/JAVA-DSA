package fundamental_problems.conversions;
import java.util.*;
public class binarytodec {

    public static int BINARYTODEC(int BinNum){
        int power = 0;
        int decNum = 0;
        while ( BinNum > 0){
            int lastdigit = BinNum%10;
            decNum = decNum+(lastdigit * (int)Math.pow(2, power));
            power++;
            BinNum = BinNum/10;
        }
        // System.out.println("decimal number of " +  BinNum + " = " + decNum);
        return decNum;
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter your binary number:");
        int userbin = sc.nextInt();


        int result = BINARYTODEC(userbin);
        System.out.println("Binary of " + userbin + " = " + result);


    }
    
}
