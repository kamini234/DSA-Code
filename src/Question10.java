import java.util.Arrays;
import java.util.LinkedList;

public class Question10 {

    public static void printFirstAndLast(String[] arr) {
        // Step 1: Convert Array to LinkedList
        LinkedList<String> list = new LinkedList<>(Arrays.asList(arr));

        // Step 2: Fetch First and Last elements
        String first = list.getFirst();
        String last = list.getLast();

        // Step 3: Print values
        System.out.println("First element: " + first);
        System.out.println("Last element: " + last);
    }

    public static void main(String[] args) {
        // Step 1: Initialize Array
        String[] animals = {"Dog", "Cat", "Elephant", "Tiger"};

        // Step 2: Call Method
        printFirstAndLast(animals);
    }
}