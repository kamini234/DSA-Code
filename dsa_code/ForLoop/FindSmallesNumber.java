package dsa_code.ForLoop;
import java.util.Arrays;
public class FindSmallesNumber {
    public static void findsmallesNumber(int[] arr){
        int min= arr[0];
        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
            min=arr[i];
            }
        }
        System.out.println("Smallest Number"+min);
    }
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};
        findsmallesNumber(arr);
    }
}
