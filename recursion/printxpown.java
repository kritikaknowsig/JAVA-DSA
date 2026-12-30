package recursion;

public class printxpown {
    
}

public static int power(int x , int n){
    if(n==0){
        return 1; 
    }
    int xnm1 = power(x, n-1);
    int xn = x * xnm1;
    return xn;
}

// optimized 

public static int Power(int x , int n){

    if(n==0){ // base case
        return 1;
    }
   int halfpowsq  = power(x, n/2) * power(x,n/2);


   // n is odd 
   if(n%2!=0){
    halfpowsq = x * halfpowsq;
   }
   return halfpowsq;
}
