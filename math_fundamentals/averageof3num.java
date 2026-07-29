// Question 1 : Write a Java method to compute the average of three numbers.

import java.util.*;
public class averageof3num {

    public static int average(int a , int b , int c){

        int result = (a+b+c)/3;
        System.out.println("Average of " + a + "," + b + "," + c +" is "+ result);
        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter A ");
        int n1 = sc.nextInt();

        System.out.print("Enter B ");
        int n2 = sc.nextInt();

        System.out.print("Enter C ");
        int n3 = sc.nextInt();

        average(n1, n2, n3);

        


    }
}
