package CollectionFramworkpracticeQuestionInterviwe;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class twoSumHashMap {
 
  public static List<Integer> twoHashMap(List<Integer> arr,int target){
Map<Integer,Integer> res = new HashMap<>();
for(int i=0;i<arr.size();i++){
    int num = arr.get(i);
    int complement = target-num;
    if(res.containsKey(complement)){
        return Arrays.asList(res.get(complement),i);
    }
    res.put(num,i);
}
return Arrays.asList(-1,-1);
  } 
  public static void main(String[] args) {
    List<Integer> arr=Arrays.asList(2,4,5,16,12);
    int target= 14;
    List<Integer> result=twoHashMap(arr,target);
System.out.println("Result :"+ result.get(0)+","+result.get(1));
  } 
}
