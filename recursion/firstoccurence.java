package recursion;

public class firstoccurence {
    // find the first occurence of an element of an array
    // we have to find the index in which the key is thier ( for the first time )
    public static void main(String[] args) {
        int arr[]= {10,2,3,4,23,23,34};
        int x = 23;
        System.out.println(check(arr, x, 0));

    }

    public static int check(int[] arr, int x, int i) {
        if (i == arr.length) {
            return -1;
        }
        if (arr[i] == x) {
            return i;
        }

        return check(arr, x, i + 1);
    }
}
