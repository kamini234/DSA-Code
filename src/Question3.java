import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question3 {
    public static void findMax(Integer[] arr){
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(arr));
        int max = Collections.max(list);
        System.out.println("Maximum element:" + max);
    }
    public static void main(String[] args) {
        Integer[] numbers = {45,12,89,32,67};
        findMax(numbers);
    }
}
