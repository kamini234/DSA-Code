import java.util.HashMap;
import java.util.Map;

public class QuestionMap10 {
 public static void updateMapValue(){
    Map<String,Integer> priceMap = new HashMap<>();
    priceMap.put("Milk",30);
    System.out.println("Old Price : " + priceMap);
    priceMap.put("Milk",35);
    System.out.println("New Price : " + priceMap);
 }   
 public static void main(String[] args) {
    updateMapValue();
 }
}
