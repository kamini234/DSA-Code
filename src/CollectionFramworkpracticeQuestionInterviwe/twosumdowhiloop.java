package CollectionFramworkpracticeQuestionInterviwe;

public class twosumdowhiloop {
  public static int[] twoSum(int[] arr,int target){
int i=0;
if(arr.length<2){
    return new int[]{-1,-1};
}  
do{
    int j=i+1;
    if(j<arr.length){
        do{
            if(arr[i]+arr[j]==target){
                return new int[]{i,j};
            }
            j++;
        }while(j<arr.length);
    }
    i++;
}while (i<arr.length -1);{
    return new int[]{-1,-1};
}
}
public static void main(String[] args) {
    int[] arr={2,11,1,4,50};
    int target=20;
    int[] Result= twoSum(arr, target);
    System.out.println("Result :"+ Result[0]+","+Result[1]);
}
}
