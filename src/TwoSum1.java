import java.util.HashMap;

public class TwoSum1 {
   public static void twoSumArray(int[] num){
    HashMap<Integer, Integer> target = new HashMap<>();
    target .put(1,3);
    target .put(3,5);
    for(int i =0; i<num.length;i++){
        target.put(num[i],i);
    }
    System.out.println("Sum number :" + target);
   } 
   public static void main(String[] args) {
    int[] num = {2,6,11,15};
    int target = 15;
    twoSumArray(num);
   }
}
