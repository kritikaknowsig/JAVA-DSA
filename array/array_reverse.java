package array;

public class array_reverse {
    public static void reverse(int number[]){
        int start = 0, end = number.length-1;
        while(start<end){
            
            //swap:-
            int temp = number[end];
            number[end] = number[start];
            number[start] = temp;
            start++;
            end--;
        }

    }
    

    public static void main(String[] args) {
        int numbers[] = {1,2,3,4,5};
        reverse(numbers);

        // for printing array
        for(int i = 0; i<numbers.length; i++){
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }
}
