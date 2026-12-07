import java.util.HashMap;
public class TopKfrequentElem {
   public static void topKfrequentElement(int[]num){
    HashMap<Integer,Integer> K = new HashMap<>();
    for(int i = 0;i<num.length;i++){
int val = num[i];
K.put(val, K.getOrDefault(val, 0)+1);
    }
    for(java.util.Map.Entry<Integer,Integer> entry : K.entrySet()){
      if(entry.getValue()>1){
         System.out.println(entry.getKey()+"(count :" +entry.getValue()+")");
      }
    }
   } 
   
   public static void main(String[] args) {
      int[] arr ={1,2,2,3,4,5};
      topKfrequentElement(arr);
   }
}
