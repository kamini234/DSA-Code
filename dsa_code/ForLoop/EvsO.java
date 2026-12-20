package dsa_code.ForLoop;

public class EvsO {
   public static void evenVsOdd(int[]arr){
    int evenCount=arr[0];
    int oddCount=arr[0];
    for(int i=0;i<arr.length;i++){
        if(arr[i]%2==0){
         evenCount++;  
        }
        else{
           oddCount++;    
        } 
    }
    System.out.println("Even"+ evenCount);
    System.out.println("Odd"+oddCount);
   }
   public static void main(String[] args) {
    int[] arr={1,2,3,4,5,6};
    evenVsOdd(arr);
   } 
}
