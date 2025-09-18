package Array;
import java.util.*;
public class SmallestNo {
    public static int getSmallest(int number[]){
        int smallest = Integer.MAX_VALUE;
        for(int i=0; i<number.length; i++){
            if(smallest > number[i]){
                smallest = number[i];
            }
        }
        return smallest;
    }
    public static void main(String[] args) {
        int number[] = {8,2,4,1,9,4,5};

        System.out.println("Your Smallest value is = "+ getSmallest(number));
    }
}
