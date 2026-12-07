public class App {
public static void printArray(int[] numbers){
    for(int i = 0; i< numbers.length;i++){
        System.out.println("Element for number"+i+":" + numbers[i]);
    }
}  
public static void main(String[] args) {
    int[] myNumber ={10,20,30,40};
    printArray(myNumber);
}  
}
