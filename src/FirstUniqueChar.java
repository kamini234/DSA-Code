import java.util.LinkedHashMap;

public class FirstUniqueChar {

    public static void firstUniqueChar(String str) {

        LinkedHashMap<Character, Integer> map = new LinkedHashMap<>();

        // Count frequency of each character
        for (char ch : str.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        // Find first character with frequency 1
        for (char ch : map.keySet()) {
            if (map.get(ch) == 1) {
                System.out.println("First Unique Character: " + ch);
                return;
            }
        }

        System.out.println("No unique character found");
    }

    public static void main(String[] args) {

        String str = "swiss";

        firstUniqueChar(str);
    }
}
