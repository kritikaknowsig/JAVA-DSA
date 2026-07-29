import java.util.*;
public class evenodd2 {

    
    public static void main(String[] args) {
        System.out.println("enter a number ");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();

        String result =((num % 2)== 0)? "Even" : "Odd" ;
        System.out.println(result);

    }
}