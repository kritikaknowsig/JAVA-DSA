import java.util.*;
public class isprime1 {
    public static void main(String[] args) {
        System.out.println("Enter a Number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        int counter = 0;


        for(int i = 1; i <= num; i++){
            if (num%i==0) {
                counter++;
            } }

            if(counter == 2){
                System.out.println("Prime");
            } else {
                System.out.println("Not prime");
            

        }
         

    }
    
}
