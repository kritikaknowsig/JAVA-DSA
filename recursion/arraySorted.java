package recursion;

public class arraySorted {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5 };
        IsSorted(arr, 0);
        System.out.println(IsSorted(arr, 0));
    }



public static boolean IsSorted(int arr[],int i){

if(i==arr.length-1){// base condition 
    return true;
}
if(arr[i]>arr[i+1]){
    return false;
}

return IsSorted(arr, i+1);
}
}