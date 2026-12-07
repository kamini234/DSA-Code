public class ArrayQuestion {
    public static void PrintArray(int[] numbers){
        for(int i =0; i< numbers.length;i++){
            System.out.println("Element at index" + i +":" + numbers[i]);
        }
    }
    public static void main(String[] args){
        int[] myNumbers ={10,20,30,40};
        PrintArray (myNumbers);
    }
}
