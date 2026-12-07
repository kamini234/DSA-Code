public class ArrayQuestion1 {
    
    public static int Sum = 0;
    public static void ArraycalculateSum(int [] arr){
        for(int i =0; i < arr.length; i++){
            Sum = Sum + arr[i];
        }
        System.out.println("Total Sum :" + Sum);
    }
    public static void main(String[] args) {
        int[] numbers={10,20,30,40};
        ArraycalculateSum(numbers);
    }
}
