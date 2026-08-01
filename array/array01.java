package array;
import java.util.*;

public class array01 {
    public static void main(String[] args) {
        
    

    int marks[] = new int[10]; // array name marks with size of 10
    Scanner sc = new Scanner(System.in);
    marks[0] = sc.nextInt();//phys
    marks[1] = sc.nextInt();//chem
    marks[2] = sc.nextInt();//maths
        System.out.println("phys:" + marks[0] +" chem:" + marks[1] + " maths:" + marks[2]);



    marks[0]= marks[0]+ 1;//<-- we can also do operations
    System.out.println("(phy marks+1) :" + marks[0]);


    marks[0] = 100;// we can update marks
    System.out.println("phy:" + marks[0]); 



    int percentage = (marks[0] + marks[1] + marks[2] )/ 3;
    System.out.println("Percentage is " +  percentage);
    }
}

    
