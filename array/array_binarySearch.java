package prctise.array;

public class array_binarySearch {

    public static int BinarySearch(int number[], int key){
       int start = 0, end = number.length-1;
       
        while(start<=end){
            int mid = (start+end)/2;

            //comparisons:-
            if(number[mid]==key){
                return mid;
            }
            if(number[mid]<key){
                start = mid+1; //then right
            }
            if(number[mid]>key){ //then left
                end = mid-1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int number[]= {10,20,30,40,50,60};
        int key = 40;
        System.out.println("INDEX FOR KEY IS :) --> " + BinarySearch(number,key) + " <--");
    }
    
}
