import java.util.Arrays;

public class PureArrayExample {
    public static void findLargestElement(int[] numbers){
        int max = numbers[0];
        for(int i = 1; i < numbers.length; i++){
            if(numbers[i] > max){
                max = numbers[i];
            }
        }
        System.out.println("Array: " + Arrays.toString(numbers));
        System.out.println("Largest element:" + max);
    }
    public static void main(String[] args) {
        int[] scores = {45,12,89,32,67};
        findLargestElement(scores);
    }
}
