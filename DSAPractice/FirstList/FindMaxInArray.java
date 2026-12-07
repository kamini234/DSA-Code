package FirstList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class FindMaxInArray {
 public static void findMaximum(Integer[] numbers){
    List<Integer> numberList = new ArrayList<>();
    for(Integer num : numbers){
        numberList.add(num);
    }
    int maxVal = Collections.max(numberList);
    System.out.println("Maximum value in the list:" + maxVal);
 }
 public static void main(String[] args) {
    Integer[] scores = {45,12,89,32,97,23};
    findMaximum(scores);
 }   
}
