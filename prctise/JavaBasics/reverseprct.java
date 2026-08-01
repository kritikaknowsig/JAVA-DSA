import java.util.*;
public class reverseprct {
    public static void main(String[] args) {
        System.out.println("enter your number that u want to reverse:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int rev = 0;
        while (num>0){
            int lastdigit = num % 10;
            rev = rev*10 + lastdigit;
            num = num/10;
        }
        System.out.println(rev);
    }
    
}
