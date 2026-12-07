package CollectionFramworkpracticeQuestionInterviwe;

public class twoSumifElse {
 public static int[] TwoSumifElse(int[] arr,int target){
    for(int i =0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]==target){
                System.out.println("Pair found at indices"+i+"and"+j);
                return new int[]{i,j};
            }else{
            }
        }
    }
    System.out.println("No matching pairfound");
    return new int[]{};
 }
 public static void main(String[] args) {
    int[] arr={30,40,10,20};
    int target=70;
    TwoSumifElse(arr,target);
 }  
}
