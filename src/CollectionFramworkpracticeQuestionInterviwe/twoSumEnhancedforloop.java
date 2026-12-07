package CollectionFramworkpracticeQuestionInterviwe;

import java.util.HashMap;
import java.util.Map;

public class twoSumEnhancedforloop {
  public static int[] twoSum(int[] arr,int target){
    Map<Integer,Integer>map=new HashMap<>();
    for(int num:arr){
        int index=map.size();
        int complement= target-num;
        if(map.containsKey(complement)){
            return new int[]{map.get(complement),index};
        }
        map.put(num,index);
        index++;
    }
      return new int[]{-1,-1}; 
  } 

  public static void main(String[] args) {
    int[] arr={2,5,7,80,50};
    int target=30;
    int[] result=twoSum(arr, target);
    System.out.println("Result :"+ result[0]+","+result[1]    );
  }
}

