import java.util.ArrayList;
import java.util.Arrays;

public class Question4 {
 public static  void convertListToArray(ArrayList<String> list){
    String[] arr = list.toArray(new String[0]);
    System.out.println("Converted Array: " + Arrays.toString(arr));

 }   
 public static void main(String[] args) {
    ArrayList<String> colors = new ArrayList<>();
    colors.add("Red");
    colors.add("Green");
    colors.add("Blue");
    convertListToArray(colors);
 }
}
