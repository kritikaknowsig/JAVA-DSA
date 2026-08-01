public class binaryy {
     public static int binarysearch(int arr[], int target){
        int low = 0; 
        int high = arr.length - 1;


        while(low<=high){
            int mid = (low+high)/2;

            if(arr[mid]==target){
                return mid;

            }else if (arr[mid]<target){
                low = mid+1;
                
            }else {
                high = mid-1;
            } 
        }
        return -1; 
    }


        public static void main(String[] args){
            int []arr = {2,4,6,8,10,12};
            int target = 12;
            int index = binarysearch(arr,target);
            System.out.println("element is: " + target + "index is :" + index );
        }
    }
