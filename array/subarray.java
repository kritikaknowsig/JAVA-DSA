package array;

public class subarray {
    public static void subarray(int number[]){
        int currentsum = 0;
        int MAXsum = Integer.MIN_VALUE;
        for(int i = 0; i<number.length; i++ ){ // for start 
            int start = i;
            for(int j = i; j<number.length;j++){//for end
                int end = j;
                currentsum = 0;
                for(int k =start; k<=end; k++){//for print
                    currentsum += number[k];// array sum ho jayenge 

                } System.out.println("Current sum :" + currentsum);
                if(MAXsum < currentsum){
                    MAXsum = currentsum;
                }

            }
            
        }
        System.out.println("Max sum is :" + MAXsum); 
    }
    
    public static void main(String[] args) {
        int number[] = {1,2,3,4};
        subarray(number);
        

    }
}
