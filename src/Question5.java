import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

public class Question5 {

    public static void sortDescending(Integer[] arr) {
        // Step 1: Convert to ArrayList
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(arr));

        // Step 2: Sort in reverse order
        Collections.sort(list, Collections.reverseOrder());

        // Step 3: Print sorted list
        System.out.println("Sorted in Descending Order: " + list);
    }

    public static void main(String[] args) {
        // Step 1: Initialize Array
        Integer[] scores = {5, 2, 9, 1, 7};

        // Step 2: Call Method
        sortDescending(scores);
    }
}