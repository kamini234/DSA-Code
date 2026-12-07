package CollectionFramworkpracticeQuestionInterviwe;

public class TwoSumWL {
 public static int[] twoSum(int[]arr,int target){
    int i=0;
    while (i<arr.length) {
int j =i+1;
while (j<arr.length) {
    if(arr[i]+arr[j]==target){
        return new int[]{i,j};
    }
    j++;
}  
i++;      
    }
    
    return new int[]{-1,-1};
 }
 public static void main(String[] args) {
    int[] arr={10,20,30,40};
    int target =50;
    int[] result = twoSum(arr, target);
     System.out.println("Indices found:"+result[0]+","+result[1]);
 }   
}
