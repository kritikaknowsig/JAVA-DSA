import java.util.*;
public class printallprimeinarnge {

    public static boolean isprime(int num){
        int counter = 0;
        for(int i =1; i<=num;i++){
            
            if(num%i==0){
                counter++;
                if(counter > 2){
                    break;
                }

            }
        }
         return counter==2;//<-- if(counter == 2){
                            //     return true;
                            // } else {
                            //     return false;
}
    

    


public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    for(int i = 1; i<=n;i++){
        isprime(i);
         if (isprime== true){
            System.out.println(i + " is PRIME");
         }
        } else {
            System.out.println();
        }
    }
}