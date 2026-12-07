import java.util.HashMap;
import java.util.Map;

public class QuestionMap5 {
  public  static void iterateMap(){
    Map<String,String> capitalMap = new HashMap<>();
    capitalMap.put("India","New Delhi");
    capitalMap.put("USA","Washington D.C");
    for(Map.Entry<String,String>entry : capitalMap.entrySet()){
        System.out.println("Country :"+ entry.getKey()+"Capital :"+ entry.getValue());
    }
  }  
  public static void main(String[] args) {
    iterateMap();
  }
}
