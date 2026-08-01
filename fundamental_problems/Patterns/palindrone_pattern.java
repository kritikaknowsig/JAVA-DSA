package fundamental_problems.Patterns;

public class palindrone_pattern {
    public static void main(String[] args) {
        int n = 5;
        for(int i = 1; i <= n; i++ ){//outer loop

            for(int j = 1; j<= n-i ; j++ ){//for spaces
                System.out.print(" ");
            }
            for(int j = i; j>=1;j--){// desending
                System.out.print(j);
            }
            for(int j = 2; j<= i; j++){// assending
                System.out.print(j);
            }
            System.out.println();
        }
    }
    
}
