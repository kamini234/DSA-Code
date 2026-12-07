package FirstList;

import java.util.Arrays;
import java.util.Collections;

public class SortArrayReverse {
    public static void sortDescending(Integer[] array){
        Arrays.sort(array,Collections.reverseOrder());
    System.out.println("Array sorted in descending oder:" + Arrays.toString(array));
    }
    public static void main(String[] args) {
        Integer[] numbers = {5,2,8,1,9,4};
        sortDescending(numbers);
    }
}
