package Array;
import java.util.*;
public class LargestNo {
    public static int getLargest(int number[]){
        int largest = Integer.MIN_VALUE;
        for(int i=0; i<number.length; i++){
            if(largest < number[i]){
                largest = number[i];
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        int number[] = {8,2,4,1,9,4,5};
        System.out.println("Your largest value is = " + getLargest(number));
    }
}
