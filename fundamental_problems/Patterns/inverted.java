package fundamental_problems.Patterns;
public class inverted {
    public static void inverted_pyramid(int n) {
        for(int i = 1; i<=n;i++){

            for(int j = 1; j<=n-i; j++){ // for spaces
                 System.out.print(" ");
            }
                 for(int j = 1; j<=i; j++){ //for stars
                    System.out.print("*");
                }
             
         System.out.println();
    }
}

    public static void main(String[] args) {
        inverted_pyramid(4);
        
    }
}

