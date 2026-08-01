import java.util.*;
public class functionwithparameter {
    public static void calculateSum (){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a:");
        int a = sc.nextInt();

        System.out.println("Enter b:");
        int b = sc.nextInt();
        int sum = a + b;

        System.out.println("sum of a + b = " + sum);


    }
    public static void main(String[] args) {
        calculateSum();
    }
}
