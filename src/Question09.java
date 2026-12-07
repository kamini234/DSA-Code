import java.util.ArrayList;
import java.util.Arrays;

public class Question09 {

    public static void mergeArrays(String[] arr1, String[] arr2) {
        // Step 1: Create ArrayList and add all from first array
        ArrayList<String> mergedList = new ArrayList<>(Arrays.asList(arr1));

        // Step 2: Add all elements from second array
        mergedList.addAll(Arrays.asList(arr2));

        // Step 3: Print merged list
        System.out.println("Merged ArrayList: " + mergedList);
    }

    public static void main(String[] args) {
        // Step 1: Initialize Arrays
        String[] groupA = {"Alice", "Bob"};
        String[] groupB = {"Charlie", "David"};

        // Step 2: Call Method
        mergeArrays(groupA, groupB);
    }
}