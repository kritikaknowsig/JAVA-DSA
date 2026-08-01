import java.util.*;
public class functionwithparameteer {

    public static int calculateSumm(int num1, int num2){ //paramters or formal parameters
        int sum = num1+ num2;
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter a:");
        int a  = sc.nextInt();

        System.out.println("enter b:");
        int b = sc.nextInt();

        int sum = calculateSumm(a, b);// arguments or actual parameters
        System.out.println("sum is :" + sum);
    }
    
}
