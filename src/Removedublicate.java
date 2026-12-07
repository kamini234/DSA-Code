import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Removedublicate {
public static void removeDuplicatesFromeArray(Integer[] arrayWithDuplicates){
    Set<Integer> uniqueSet = new HashSet<>(Arrays.asList(arrayWithDuplicates));
    System.out.println("Unique elements:" + uniqueSet);
}   
public static void main(String[] args) {
    Integer[] numbers = {1,2,3,2,4,1,5,3};
    removeDuplicatesFromeArray(numbers);
} 
}
