import java.util.HashMap;
import java.util.Map;

public class QuestionMap1 {
    public static void createAndPrintMap(){
        Map<Integer,String>students = new HashMap<>();
        students.put(101,"Rahul");
        students.put(102,"Priya");
        students.put(103,"Amit");
        System.out.println("Students Map :" + students);
    }
    public static void main(String[] args) {
        createAndPrintMap();
    }
}
