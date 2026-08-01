import java.util.*;
public class productwithfunction {


    public static int calculateproduct(int num1, int num2){
        int result = num1 * num2;
        System.out.println("Answer is:" + result);
        return (result);
     }

     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a:");
        int a = sc.nextInt();

        System.out.println("Enter b:");
        int b = sc.nextInt();

        int product = calculateproduct(a,b);
     }
}