import java.util.HashMap;

public class ValidAnagram {
    public static boolean validAnagram(String s, String t){
      if(s.length() != t.length()){
        return false;
      }
        HashMap<Character,Integer> set = new HashMap<>();
        for(int i =0;i<s.length(); i++){
            char ch = s.charAt(i);
            set.put(ch, set.getOrDefault(ch,0) +1);
        }
        for(int i = 0; i< t.length(); i++){
            char ch = t.charAt(i);
            if(!set.containsKey(ch)){
                return false;
            }
            set.put(ch, set.get(ch) - 1);
            if(set.get(ch) == 0){
                set.remove(ch);
            }
        }
        return set.isEmpty();
    }
    public static void main(String[] args) {
        String s = "anagram";
        String t = "nagaram";
        boolean result = validAnagram(s,t);
        System.out.println("Is Valid Anagram:" + result);
    }
    
}
