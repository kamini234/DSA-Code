package CollectionFramworkpracticeQuestionInterviwe;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LarrayListfindL {
public static int findlargest(int[] arr){
    List<Integer> sum= new ArrayList<>();
for(int num : arr){
    sum.add(num);
}
    int max = Collections.max(sum);
return max;
}

public static void main(String[] args) {
 int[] arr={12,45,7,89,23,56};
 int result= findlargest(arr); 
 System.out.println(result);  
}

}
