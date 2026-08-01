package prctise.array;

public class kadanes {

    public static void max(int num[]){
        int cs = 0;
        int ms = Integer.MIN_VALUE;

        for(int i= 0; i<num.length;i++){
            cs = Math.max(num[i]+cs, num[i]);
            ms = Math.max(ms, cs);
        }
        System.out.println("max sum is :" + ms);
    }
    

    public static void main(String[] args) {
        int numbers[] = {8,2,-3,-1,-2,-29};
        max(numbers);
    }
}
