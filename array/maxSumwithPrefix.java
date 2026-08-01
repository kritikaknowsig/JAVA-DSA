package prctise.array;

public class maxSumwithPrefix {
    public static void max_subarray_sumwithprefix(int number[]){
        int currentsum = 0;
        int Maxsum = Integer.MIN_VALUE;
        int prefix[] = new int[number.length];

        prefix[0] = number[0];
        //calculating prefix:-

        for(int i = 1; i<number.length;i++){
            prefix[i]  = prefix[i-1] + number[i];
        }

        for(int i = 0; i<number.length;i++){//start
            int start = i;
            for(int j = i; j < number.length; j++){//end
                int end = j;
            
            currentsum = (start == 0) ? prefix[end] : prefix[end]-prefix[start-1]; // har pair ka sum (currentsum)
        }
        if(Maxsum<currentsum){
            Maxsum =currentsum;
        }
    }
    System.out.println("max sum is :" + Maxsum);
}


public static void main(String[] args) {
    int number[]= {1,2,3,4,5,6};
    max_subarray_sumwithprefix(number);

}
}
