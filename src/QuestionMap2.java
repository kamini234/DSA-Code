import java.util.HashMap;
import java.util.Map;

public class QuestionMap2 {
  public static void getValueBykey(int rollNo){
    Map<Integer,String> studentMap = new HashMap<>();
    studentMap.put(1,"Aman");
    studentMap.put(2,"Neha");
    studentMap.put(3,"Rohan");
    String name = studentMap.get(rollNo);
    System.out.println("rollNo" + rollNo+"Name : " + name);
  }  
  public static void main(String[] args) {
    getValueBykey(0);
  }
}
