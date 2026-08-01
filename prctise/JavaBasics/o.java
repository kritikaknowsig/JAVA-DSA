import java.util.*;
public class o {
    public static boolean prime(int num1){
        int counter = 0;
        for(int i =1; i<=num1;i++){
            if(num1%i==0){
            counter++;
        
        
            if(counter>2){
            break;
            
        }
    }
}
     
     return (counter == 2);

    }
    
 public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("ENTER YOUR (N) NUMBER:");
    int n = sc.nextInt();
    
    for(int i = 1; i<=n; i++){

        if(prime(i)== true){
            System.out.println( i + " is PRIME");
        }
    }
 }
}
