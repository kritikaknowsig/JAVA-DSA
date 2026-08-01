package fundamental_problems.print;
import java.util.*; 
public class age {
    public static void main(String[] args) {
        System.out.print("enter a age ");
         Scanner sc = new Scanner(System.in);
         int age = sc.nextInt();
         if (age >= 18){
            System.out.print("you are adult");
         } else if (age>=13 && age <= 17){
            System.out.print("your are a teenager");
         } else {
            System.out.print("you are a child");
         }



        
    }
}
