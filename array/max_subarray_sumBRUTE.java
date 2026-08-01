package array;

public class max_subarray_sumBRUTE {

    public static void MAXsubarraySUM(int number[]){
        int currentsum = 0;
        int MAXsum = Integer.MIN_VALUE;

        for(int i= 0; i<number.length; i++){

            for(int j = i; j<number.length; j++){
                currentsum = 0;

                for(int k=i; k<=j; k++ ){
                    currentsum += number[k];

                } System.out.println("CURRENT IS:" + currentsum);
                if(MAXsum < currentsum){
                    MAXsum = currentsum;
                }
            }
        }
        
        System.out.println("MAX SUM IS :" + MAXsum);
    }

    public static void main(String[] args) {
        int number[] = {1,2,3,4,10};
        MAXsubarraySUM(number);
    }
}

