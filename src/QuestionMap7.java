import java.util.Map;
import java.util.TreeMap;

public class QuestionMap7 {
 public static void showSortedMap(){
    Map<Integer,String> sortedMap = new TreeMap<>();
    sortedMap.put(40,"forty");
    sortedMap.put(10,"Ten");
    sortedMap.put(20,"Twenty");
    System.out.println("TreeMap(Sorted Order):" +sortedMap);
 } 
 public static void main(String[] args) {
    showSortedMap();
 }  
}
