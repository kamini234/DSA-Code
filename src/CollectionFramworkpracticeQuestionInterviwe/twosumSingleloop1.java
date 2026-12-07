package CollectionFramworkpracticeQuestionInterviwe;
import java.util.*;
import java.util.HashMap;
import java.util.Map;

public class twosumSingleloop1 {
 

public static int[] twosumSingleloop(int[] arr, int targetSum) {

    Map<Integer, Integer> map = new HashMap<>();

    for(int i = 0; i < arr.length; i++) {

        int complement = targetSum - arr[i];

        if(map.containsKey(complement)) {

            return new int[]{map.get(complement), i};
        }

        map.put(arr[i], i);
    }

    return new int[]{-1, -1};
}
public static void main(String[] args) {
    int[] arr={1,5,30,60};
    int target=13;
    int[] Result=twosumSingleloop(arr,target);
    System.out.println("Result :"+Result[0]+","+Result[1]);
}
}
