package recursion;
public class print1to10 {
    public static void Print(int n) {
        if(n == 1){
            System.out.println(n );
            return ;
        }
        
        System.out.println(n + " ");
        Print(n-1);
    }
    public static void main(String[] args) {
        int n = 15;
        Print(n);
    }

    
}
