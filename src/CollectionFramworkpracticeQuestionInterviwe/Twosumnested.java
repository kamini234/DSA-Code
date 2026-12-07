package CollectionFramworkpracticeQuestionInterviwe;

public class Twosumnested {
 public static int[] Twosumnested(int arr[], int target){
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==target){
                return new int[]{i,j};
            }
        }
    }
    return new int[]{-1,-1};
 }   
 public static void main(int[] sum) {
    int[] arr={2,7,11,5,8};
     int target=13;
     int[] res= Twosumnested(arr,target);
     System.out.println("Result :"+res[0]+","+res[1]);
 }
}
