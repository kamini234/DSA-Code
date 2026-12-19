package dsa_code.ForLoop;
import java .util.Arrays;
public class PrintEl {
   public static void printNumber(int[] arr){
    int sum=0;
for(int i=0;i<arr.length;i++){
sum=sum + arr[i];
System.out.print(arr[i]+ "");
}
System.out.println();
System.out.println("sum ="+sum);
   } 
   public static void main(String[] args) {
    int[] arr={1,2,3,4,5,6};                    
    printNumber(arr);
   }
}
