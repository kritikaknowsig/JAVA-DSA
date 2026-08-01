public class funtion_oveloading {
    public static int sum(int a , int b){
        return a+b;
    }

    public static float sum(float a, float b){
        return a+b;
    }

    public static void main(String[] args) {
        System.out.println(sum(2.3f, 4.4f));
        System.out.println(sum(2,4));
    }
    
}
