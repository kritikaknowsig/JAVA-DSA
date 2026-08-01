package array;

public class length_of_array {

    //looping with array

    public static void update(int mark[]) {
        for(int i = 0; i< mark.length; i++){
            mark[i]= mark[i]+1;
            

        }
    }
    public static void main(String[] args) {
        int marks[] = new int[20];
        System.out.println("Length of array: " + marks.length); // lenght = size 
        int mark []= {10, 38,28,12,39,34};
        update(mark);
        
        for(int i= 0; i< mark.length; i++ ){
            System.out.println(mark[i]);
        }
    }
    
}
