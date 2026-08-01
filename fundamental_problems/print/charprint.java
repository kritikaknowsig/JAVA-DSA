package fundamental_problems.print;
public class charprint {
    public static void main(String[] args) {
        
        for(char i = 'a'; i <= 'd'; i++){
            for (char j = 'a'; j<=i ; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
