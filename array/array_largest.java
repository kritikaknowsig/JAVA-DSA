package array;
import java.util.*;
public class array_largest {

    public static int getLargest(int number[]){
        int Largest = Integer.MIN_VALUE; // -infinity
        int Smallest = Integer.MAX_VALUE; // +infinity

        for(int i= 0; i<number.length; i++){
            if(number[i]>Largest){
                Largest = number[i];
            }

            if (number[i]<Smallest){
                Smallest = number[i];
            }
        }
        System.out.println("SMALLEST VALUE IS :) -->" + Smallest);
        return Largest;
    }

    public static void main(String[] args) {
        int number[]= {10,20,30,40,50,70,30,80,2};
        int result = getLargest(number);
        System.out.println("LARGEST VALUE IS :) --> "+ result);
    }
    
}
