import java.util.*;
public class binomial {

    public static int calculatefactorial(int num){
        int factorial= 1;
            for(int i = 1; i <= num ; i++){
            factorial = factorial*i;
        } 
            // System.out.println("Factorial is:" + factorial);
            
            return factorial;
        }

        

        public static int calculatebinomial(int n, int r){
            int fact_n = calculatefactorial(n);
            int fact_r = calculatefactorial(r);
            int fact_nmr = calculatefactorial(n-r);

            int result = fact_n / (fact_r * fact_nmr);
            System.out.println("binomial is " + result);
            return result;
        }




    public static void main(String[] args){
         Scanner sc = new Scanner(System.in);


        System.out.println("Enter n: ");
         int N = sc.nextInt();
         System.out.println("Enter r: ");
         int R = sc.nextInt();

         int binomialR = calculatebinomial(N,R);

        
    }
    }