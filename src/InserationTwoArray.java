import java.util.HashSet;

public class InserationTwoArray {
 public static void inserationTwoArrays(int[] num){
    HashSet<Integer> student = new HashSet<>();
for(int i=0;i<num.length;i++){
   student.add(num[i]);
}
 System.out.println("Value :" + student);
 }   
 public static void main(String[] args) {
    int [] num ={1,3,5,7};

     inserationTwoArrays(num);
 }
}
