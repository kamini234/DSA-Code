public class CalculateS {
 public static void CalculateSum(int[] arr){
    int sum = 0;
    for(int i =0; i < arr.length; i++){
        sum = sum + arr[i];
    }
    System.out.println("Total Sum: " + sum);
 } 
 public static void main(String[] args) {
    int[] numbers = {10,20,30,40};
    CalculateSum(numbers);
 }   
}
