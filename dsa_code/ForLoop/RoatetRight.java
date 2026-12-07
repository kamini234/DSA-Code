package dsa_code.ForLoop;
import java.util.Arrays;
public class RoatetRight {
    public static void roatetRight(int[] arr){
        int last=arr[arr.length-1];
        for(int i=arr.length-1;i>0;i--){
            arr[i]=arr[i]-1;
        }
        arr[0]=last;
    }
    public static void main(String[] args){
        int[] arr={10,20,30,40,50};
        roatetRight(arr);
        System.out.println(Arrays.toString(arr));
    }
}
