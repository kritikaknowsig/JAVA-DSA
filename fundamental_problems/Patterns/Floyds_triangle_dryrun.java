package fundamental_problems.Patterns;
import java.util.*;
public class Floyds_triangle_dryrun {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("ENTER YOUR NUMBER:");
        int n = sc.nextInt();
        int counter = 1;                          // counter = 1

    for(int i=1; i<=n; i++) {                 

    // ---------- i = 1 ----------
    for(int j=1; j<=i; j++) {             // j=1<=1 ✓ chalega, j=2<=1 ✗ ruk jayega
        System.out.print(counter+" ");    // j=1: print 1
        counter++;                        //       counter = 1+1 = 2
    }
    System.out.println();                 // naya line

    // ---------- i = 2 ----------
    for(int j=1; j<=i; j++) {             // j=1,2 <=2 ✓ chalega, j=3 ✗ ruk jayega
        System.out.print(counter+" ");    // j=1: print 2
        counter++;                        //       counter = 2+1 = 3
        System.out.print(counter+" ");    // j=2: print 3
        counter++;                        //       counter = 3+1 = 4
    }
    System.out.println();                 // naya line

    // ---------- i = 3 ----------
    for(int j=1; j<=i; j++) {             // j=1,2,3 <=3 ✓, j=4 ✗ ruk jayega
        System.out.print(counter+" ");    // j=1: print 4
        counter++;                        //       counter = 4+1 = 5
        System.out.print(counter+" ");    // j=2: print 5
        counter++;                        //       counter = 5+1 = 6
        System.out.print(counter+" ");    // j=3: print 6
        counter++;                        //       counter = 6+1 = 7
    }
    System.out.println();                 // naya line

    // ---------- i = 4 ----------
    for(int j=1; j<=i; j++) {             // j=1,2,3,4 <=4 ✓, j=5 ✗ ruk jayega
        System.out.print(counter+" ");    // j=1: print 7
        counter++;                        //       counter = 7+1 = 8
        System.out.print(counter+" ");    // j=2: print 8
        counter++;                        //       counter = 8+1 = 9
        System.out.print(counter+" ");    // j=3: print 9
        counter++;                        //       counter = 9+1 = 10
        System.out.print(counter+" ");    // j=4: print 10
        counter++;                        //       counter = 10+1 = 11
    }
    System.out.println();                 // naya line

    // i = 5 → condition 5<=4 FALSE → outer loop yahin ruk jaata hai
}
    }
    
}
