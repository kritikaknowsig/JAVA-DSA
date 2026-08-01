import java.util.*;
public class prime_prct {

    public static void isprime(int num){
        int counter = 0;
        for(int i =1; i<=num;i++){
            
            if(num%i==0){
                counter++;
                if(counter > 2){
                    break;
                }

            }
            
        }
        if(counter==2){
                System.out.println("PRIME");
        }
        else {
                System.out.println("NOT PRIME");
        }
        
        
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        isprime(a);
                
    
    } 
}
