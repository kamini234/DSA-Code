public class PrintE {
  public static void printElements(int[] arr){
    for(int i = 0; i <arr.length; i++){
        System.out.println("Value:" + arr[i]);
    }
  } 
  public static void main(String[] args) {
    int[] scores = {5,10,15,20};
    printElements(scores);
  } 
}
