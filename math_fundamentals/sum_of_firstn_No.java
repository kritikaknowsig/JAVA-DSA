import java.util.*;
public class sum_of_firstn_No {
    public static void main(String[] args) {
        System.out.println("Enter your number:");
         Scanner sc = new Scanner(System.in);
         int n = sc.nextInt();
         int i = 1;
         int sum = 0;
         while (i<=n){
        sum += i;
        i++;
    }
    System.out.println("sum is "+sum);

}
}
