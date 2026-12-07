package CollectionFramworkpracticeQuestionInterviwe;

import java.util.HashMap;

public class TwosumHM {
 public static int[] twosumhm(int[] arr,int target){
    HashMap<Integer,Integer>map=new HashMap<>();
    for(int i=0;i<arr.length;i++){
        int Comparable=target-arr[i];
        if(map.containsKey(Comparable)){
            return new int[]{map.get(Comparable),i};
        }
        map.put(arr[i], i);
    }
    return new int[]{};
 }   
 public static void main(String[] args) {
    int[] arr={20,30,40,10};
    int target=60;
    int[] result = twosumhm(arr, target);
    if(result.length ==2){
        System.out.println("Indices found:"+ result[0]+","+result[1]);
    }else{
        System.out.println("No pair found");
    }
 }
}
