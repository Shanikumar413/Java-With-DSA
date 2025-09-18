package Array;

public class linearSearch {
    public static  int linear(int numbers[],int key){
        for(int i=0; i<numbers.length; i++) {
            if(numbers[i] == key){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10,12,14,16};
        int key = 8;
        int index = linear(numbers,key);

        if(index == -1) {
            System.out.println("Your key is not found!");
        } else {
            System.out.println("Your key is at Index :-) " + index);
        }

    }
}
