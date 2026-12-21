package dsa_code.ForLoop;

public class LinearSearch {
   public static void linearSearch(int[] arr,int target){
    boolean found=false;
    for(int i=0;i<arr.length;i++){
        if (arr[i]==target){
           found=true;
           System.out.println("Found at index"+i);
           break;
        }
    }
        if(!found){
            System.out.println("Not found");
        }
    }
    
   public static void main(String[] args) {
    int[]arr={4,8,15,16,23};
    linearSearch(arr, 15);
   }
}
