package fundamental_problems.print;
 import java.util.*;
 public class thermometer {
    public static void main(String[] args) {
        
    System.out.println("Enter your temperature");
    Scanner sc = new Scanner(System.in);
    double temp = sc.nextDouble();

    if(temp>100){
        System.out.println("you have FEVER!!");
    } else {
        System.out.println("you dont have fever");
    }


    
    }

}