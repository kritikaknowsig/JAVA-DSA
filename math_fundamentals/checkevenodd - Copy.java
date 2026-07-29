//  Write a method named isEven that accepts an int argument. The method
// should return true if the argument is even, or false otherwise. Also write a program to test your
// method
import java.util.*;
public class checkevenodd {
    public static int isEven(int Num){
        while(true){
            if(Num%2==0){
            System.out.println(Num + " is EVEN");
            break;

        }
            else{
                System.out.println(Num +" is ODD");
                break;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("ENTER YOUR NUMBER :");
        int num = sc.nextInt();

        isEven(num);
    }
}
