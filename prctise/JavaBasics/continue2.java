import java.util.*;
public class continue2 {
    public static void main(String[] args) {
        
        System.out.print("Enter your number:");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        for(int i = 1; i <=num ; i++){
            if (i%10==0){
                continue;
            }
            
            System.out.println(i);
        } 

        }
    }
    

