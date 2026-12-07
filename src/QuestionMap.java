
import java.util.LinkedHashMap;
import java.util.Map;

public class QuestionMap {
 public static void threeFindnumber(){
Map<String,Integer> studentMap = new LinkedHashMap<>();
  studentMap.put("Delhi",101);
  studentMap.put("Mumbi",102);
  System.out.println("LinkedHashMap(Inseration Order) :" + studentMap );
 }   
 public static void main(String[] args) {
    threeFindnumber();
 }
 
}
