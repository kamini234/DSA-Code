import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class findMaxInArray {

    public static void findMaximum(Integer[]number){

        List<Integer> numberList = new ArrayList<>();
        
        for(Integer num : number){
            numberList.add(num);
        }

        int maxVal = Collections.max(numberList);

        System.out.println("Maximum value in the list : " + maxVal);
    }

    public static void main(String[] args) {

        Integer[] score = {45,12,8,32,97,23};
        
        findMaximum(score);
    } 
}
