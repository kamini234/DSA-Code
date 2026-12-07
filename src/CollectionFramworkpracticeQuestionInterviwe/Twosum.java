package CollectionFramworkpracticeQuestionInterviwe;

public class Twosum {
   public static void twosumNumber(int[] arr, int target){
    for(int i =0;i<arr.length;i++){
        for(int j=i+1;j<arr.length;j++){
            if(arr[i]+arr[j]== target);
            System.out.println("Sum Number:" +arr[i]+arr[j]);
        }
    }
   } 
   public static void main(String[] args) {
    int arr[] ={1,2,30,40};
    twosumNumber(arr,40);
   }
}