package dsa_code.ForLoop;

public class LargeMaxime {
   public static void largeMaxime(int[] arr){
    int max=arr[0];
    for(int i=1;i<arr.length;i++){
    if(arr[i]>max){
        max=arr[i];
    }
    }
    System.out.println("max"+max);
   } 
   public static void main(String[] args) {
    int[] arr={4,6,8,7,9};
    largeMaxime(arr);
   }
}
