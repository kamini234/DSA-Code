package dsa_code.ForLoop;

public class CountManyNumber {
public static void countManyNumber(int[]arr,int target){
    int count=0;
    for(int i=0;i<arr.length;i++){
        if(arr[i]==target){
count++;
        }
    }
    System.out.println("Count ="+ count);
} 
public static void main(String[] args) {
    int[] arr={2,5,2,8,2,9};
    countManyNumber(arr, 2);
}   
}
