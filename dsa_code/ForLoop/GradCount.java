package dsa_code.ForLoop;

public class GradCount {
  public static void gradCount(int marks){
    
    if(marks >=80){
        System.out.println("Grad A");
    }
    else if(marks>=60) {
        System.out.println("Grad B");
    } 
    else if (marks>=40) {
      System.out.println();
    }
    else {
       System.out.println("Fail"); 
    }
  } 
  public static void main(String[] args) {
    gradCount(85);
    gradCount(65);
    gradCount(65);
  } 
}
