import java.util.ArrayList;
import java.util.Arrays;

public class Question06 {

    public static void checkElement(String[] arr, String target) {
        // Step 1: Convert to ArrayList
        ArrayList<String> list = new ArrayList<>(Arrays.asList(arr));

        // Step 2: Check presence
        boolean exists = list.contains(target);

        // Step 3: Print result
        System.out.println("Is '" + target + "' present? " + exists);
    }

    public static void main(String[] args) {
        // Step 1: Initialize Array
        String[] cities = {"Delhi", "Mumbai", "London", "Tokyo"};

        // Step 2: Call Method
        checkElement(cities, "London");
        checkElement(cities, "Paris");
    }
}