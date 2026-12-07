import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedList;

public class Question08 {

    public static void reverseArray(Integer[] arr) {
        // Step 1: Convert Array to LinkedList
        LinkedList<Integer> list = new LinkedList<>(Arrays.asList(arr));

        // Step 2: Reverse using Collections
        Collections.reverse(list);

        // Step 3: Print Reversed List
        System.out.println("Reversed LinkedList: " + list);
    }

    public static void main(String[] args) {
        // Step 1: Initialize Array
        Integer[] numbers = {1, 2, 3, 4, 5};

        // Step 2: Call Method
        reverseArray(numbers);
    }
}