import java.util.HashSet;

public class LongestCons {
    public static int longestConsecutive(int[] nums){
        if(nums == null || nums.length == 0){
         return 0;   
        }
        HashSet<Integer> student = new HashSet<>();
        for(int num : nums){
            student.add(num);
        }
        int maxLength = 0;
        for(int num : student){
            if(!student.contains(num - 1)){
                int currentNum = num;
                int currentStreak  = 1;
                while(student.contains(currentNum + 1)){
                   currentNum += 1;
                   currentNum += 1;
                
            }
            maxLength = Math.max(maxLength,currentStreak);
        }
    }
    return maxLength;

}
public static void main(String[] args) {
    int[] arr = { 100,4,200,1,3,2};
    int result = longestConsecutive(arr);
    System.out.println("Longest Consecutive Sequence Length : " + result);
   }
}
