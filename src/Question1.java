import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Question1 {
public static void convertAndAdd(String[] arr){
    List<String> list = new ArrayList<>(Arrays.asList(arr));
    list.add("Mango");
    System.out.println("ArrayList after adding element:" + list);
} 
public static void main(String[] args) {
    String[] fruits = {"Apple", "Banana","Orange"};
    convertAndAdd(fruits);
}   
}
