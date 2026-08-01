import java.util.*;
public class computethesum {
    public static int sumcompute(int num){
        int sum = 0;
        while(num!=0){
            int lastdigit = num%10;
            sum = sum + lastdigit;
            System.out.println(sum);
            num = num/10;
        }

        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER YOUR NUMBER:");
        int input = sc.nextInt();
        sumcompute(input);
    }
    
}
