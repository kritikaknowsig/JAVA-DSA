package fundamental_problems.print;
import java.util.*;
public class week {
    public static void main(String[] args) {

        System.out.print("Enter week number:");
        Scanner sc = new Scanner(System.in);
        int week = sc.nextInt();

        switch (week) {
            case 1:System.out.println("Monday");
                
                break;

             case 2:System.out.println("Tuesday");
                
                break;

             case 3:System.out.println("Wednesday");
                
                break;
            
             case 4:System.out.println("Thusday");
                
                break;

             case 5:System.out.println("Friday");
                
                break;

             case 6:System.out.println("Saturday");
                
                break;

             case 7:System.out.println("Sunday");
                
                break;
        
            default: System.out.println("There are only 7 days in a week");
               
            break;
        }


        
    }
    
}
