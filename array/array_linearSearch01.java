package array;

public class array_linearSearch01 {
    public static int linearsearch(int number[] , int key){
        for(int i=0; i < number.length; i++){
            if(number[i] == key){
                return i;
            }
            
        }
            return -1;  
    }


    public static int linearsearch_menu(String[] menu , String target){
        for(int i=0; i < menu.length; i++){
            if(menu[i] == target){
                return i;
            }
        }
        return -1;
    }
    
    public static void main(String[] args) {

        int number[] = {10,20,30,40,50};
        int key = 11;

        int index = linearsearch(number,key);
        if(index == -1){
            System.out.println("INDEX NOT FOUND :(");
        } else {
            System.out.println("KEY IS AT INDEX:) -->" + index);
        }
        



        String a [] = {"samosa", "vada pav", "chat",};
        String target = "samosa";
        int Index = linearsearch_menu(a, target);
        if(Index == -1){
            System.out.println("THIS ITEM NOT FOUND :( ");
        }
        else {
            System.out.println("THIS ITEM IS AT INDEX :) -->" + Index);
        }



    }
}
