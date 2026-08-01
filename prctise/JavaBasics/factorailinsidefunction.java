import java.util.*;
public class factorailinsidefunction {
    
    public static int calculatefactorial(int num){
        int factorial= 1;
            for(int i = 1; i <= num ; i++){
            factorial = factorial*i;
        } 
            System.out.println("Factorial is:" + factorial);
            
            return factorial;
        }


        public static void main(String[] args){
            
        Scanner sc = new Scanner(System.in);

            System.out.print("Enter a:");
            int a = sc.nextInt();

            int result = calculatefactorial(a);


            
        }
    }

