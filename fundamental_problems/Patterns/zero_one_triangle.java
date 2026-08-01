package fundamental_problems.Patterns;

public class zero_one_triangle {
    public static void main(String[] args) {
        int n = 5; // n is number of lines 
        for (int i = 1; i<= n; i++){ // line
            for ( int j = 1; j<=i; j++){ // j<=i i times 
                if ( (i+j) % 2 == 0){
                    System.out.print("1" + " ");
                } else {
                    System.out.print("0" + " ");
                }

            } 
            System.out.println();
        }
    }
    
}
