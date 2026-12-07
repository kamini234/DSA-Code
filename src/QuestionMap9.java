import java.util.HashMap;
import java.util.Map;

public class QuestionMap9 {

 public static void CountCharFrequency(String text){
    Map<Character,Integer> freqMap = new HashMap<>();
    for(char ch : text.toCharArray()){
        freqMap.put(ch,freqMap.getOrDefault(ch,0)+1);
    }
    System.out.println("Character Frequencies :" + freqMap);
 }   
 public static void main(String[] args) {
    CountCharFrequency("Hello");
 }
}
