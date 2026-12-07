import java.util.ArrayList;
import java.util.Arrays;

public class Question07 {

    public static void removeValue(Integer[] arr, Integer target) {
        // Step 1: Convert Array to ArrayList
        ArrayList<Integer> list = new ArrayList<>(Arrays.asList(arr));

        // Step 2: Remove element
        list.remove(target);

        // Step 3: Print updated list
        System.out.println("List after removing " + target + ": " + list);
    }

    public static void main(String[] args) {
        // Step 1: Initialize Array
        Integer[] numbers = {10, 20, 30, 40, 50};

        // Step 2: Call Method
        removeValue(numbers, 30);
    }
}