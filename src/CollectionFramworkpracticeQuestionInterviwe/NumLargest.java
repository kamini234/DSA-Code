package CollectionFramworkpracticeQuestionInterviwe;

public class NumLargest {
  public static int findLargest(int[] arr){
    int max= arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]>max){
max=arr[i];
        }
    }
    return max;
  }  
  public static void main(String[] args) {
    int[] arr={25, 10, 75, 30, 90, 15};
    int result= findLargest(arr);
    System.out.println(result);
  }
}
