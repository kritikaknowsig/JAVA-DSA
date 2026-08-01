package fundamental_problems.calculator;
import java.util.*;

public class calculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter A:");
        int a = sc.nextInt();

        System.out.println("Enter operation:");
        char operator = sc.next().charAt(0);

        System.out.println(" Enter B:");
        int b = sc.nextInt();

        switch (operator) {
            case '+': System.out.println(a+b);
                break;

             case '-': System.out.println(a-b);
                break;

             case '*': System.out.println(a*b);
                break;

             case '/':
                if(b == 0){
                    System.out.println("Error: Division by zero is invalid");
                }else{
                    System.out.println(a/b);
                }
                
                break;

             case '%': if(b == 0){
                    System.out.println("Error: Division by zero is invalid");
             }else{
                System.out.println(a%b);
             }
                break;

            default : System.out.println(" this calculator is not tht advance");
                break;
        }

    }

}
