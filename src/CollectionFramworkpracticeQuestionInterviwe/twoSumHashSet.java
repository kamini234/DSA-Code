package CollectionFramworkpracticeQuestionInterviwe;

import java.util.HashSet;
import java.util.Set;

public class twoSumHashSet {
 public static int[] twoSumSet(int[] arr, int targetSum) {

    Set<Integer> set = new HashSet<>();

    for(int i = 0; i < arr.length; i++) {

        int complement = targetSum - arr[i];

        if(set.contains(complement)) {

            for(int j = 0; j < i; j++) {

                if(arr[j] == complement) {
                    return new int[]{j, i};
                }
            }
        }

        set.add(arr[i]);
    }

    return new int[]{-1, -1};
}  
public static void main(String[] args) {
    int[] arr={5,8,9,19};
    int target=16;
    int[] result=twoSumSet(arr, target);
    System.out.println("Result :"+result[0]+"," +result[1]);
} 
}
