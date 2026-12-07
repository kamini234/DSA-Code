import java.util.HashMap;
import java.util.Map;

public class QuestionMap8 {
 public static void checkSizeAndClear(){
    Map<String,Integer> map = new HashMap<>();
    map.put("A",1);
    map.put("B",2);
    System.out.println("Map Size :" + map.size());
    map.clear();
    System.out.println("After clear Empty there : " + map.isEmpty());
 }   
 public static void main(String[] args) {
    checkSizeAndClear();
 }
}
