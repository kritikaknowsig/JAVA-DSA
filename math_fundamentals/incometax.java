import java.util.*;
public class incometax {
    public static void main(String[] args) {

        System.out.println("Enter Amount");

        Scanner sc = new Scanner(System.in);
        int rupees = sc.nextInt();

        if ( rupees < 500000){
            System.out.println("0% income tax");
        } else if ( rupees >=500000 && rupees<= 1000000 ){
                System.out.println("20% income tax");
            } else {
                System.out.println(" 30% income tax");
            }
        }

        
    }

