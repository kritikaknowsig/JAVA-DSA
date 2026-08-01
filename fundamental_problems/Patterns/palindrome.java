package fundamental_problems.Patterns;
/*Question 3 : Write a Java program to check if a number is a palindrome in Java? ( 121 is a
palindrome, 321 is not)
A number is called a palindrome if the number is equal to the reverse of a number e.g., 121 is a
palindrome because the reverse of 121 is 121 itself. On the other hand, 321 is not a
palindrome because the reverse of 321 is 123, which is not equal to 321. */

import java.util.*;
public class palindrome {
    
public static void Palindrome(int num){
    int original = num;
    int reverse = 0;
    while(num > 0){
        int lastdigit = num%10;
        reverse = reverse * 10 + lastdigit;
        num = num/10;
    }
    
    if(original == reverse){
        System.out.println(original + " is a palindrome , reverse of this number is "+ reverse);
    } 
    else {
        System.out.println(original + " is not a palindrome, reverse of this number is "+ reverse);
    }
}


public static void main(String[] args){
    Scanner sc = new Scanner(System.in);
    System.out.print("ENTER YOUR NUMBER:");
    int n = sc.nextInt();
    Palindrome(n);
}
}
