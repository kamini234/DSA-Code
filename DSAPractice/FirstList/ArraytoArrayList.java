package FirstList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
public class ArraytoArrayList {
 public static void ArraytoArrayList (String [] inputArray){
List <String> List = new ArrayList<>(Arrays.asList(inputArray));
List.add("Date");
System.out.println("Converted ArrayList with added element :" +List);
 }
 public static void main(String[] args) {
    String[] fruits ={"Apple",  "Banana" , "Cherry"};
    ArraytoArrayList(fruits);
 }
    
 }    

