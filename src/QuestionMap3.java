import java.util.HashMap;
import java.util.Map;

public class QuestionMap3 {
  public static void checkKeyExists(String KeyTocheck)
  {
    Map<String,Integer> items = new HashMap<>();
    items.put("Apple",50);
    items.put("Banana",20);
    if(items.containsKey(KeyTocheck)){
        System.out.println(KeyTocheck + "map me presenthave");
    }else{
        System.out.println(KeyTocheck+"map me hai ");
    }
  }  
  public static void main(String[] args) {
    checkKeyExists("Apple");
    checkKeyExists("Mango");
  }
}
