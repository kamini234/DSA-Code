import java.util.Arrays;
import java.util.LinkedList;

public class Question2 {
 public static  void modifyLinkedList(Integer[] arr){
    LinkedList<Integer> list = new LinkedList<>(Arrays.asList(arr));
    list.addFirst(5);
    list.addLast(50);
    System.out.println("LinkedList after addFirst and addLast: " + list);
 } 
 public static void main(String[] args) {
    Integer[] numbers = {10,20,30,40};
    modifyLinkedList(numbers);
 }  
}
