package CollectionFramworkpracticeQuestionInterviwe;

public class TwoSumNl {
  public static int[] twoSumNl(int[] arr,int target){
    for(int i=0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==target){
                return new int[]{i,j};
            }
        }
    }
    return new int[]{};
  } 
  public static void main(String[] args) {
    int[] arr={10,20,30,40};
    int target = 30;
    int[] result=twoSumNl(arr, target);{
        if(result.length==2){
            System.out.println("Indices:"+result[0]+","+result[1]);
        }else{
            System.out.println("No two sum Solution found");
        }
    }
  } 
}
