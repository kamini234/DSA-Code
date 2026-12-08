package dsa_code.ForLoop;

public class PrintpostiveNum {
    public static void printPostiveN(int n){
        if(n>0){
            System.out.println("Postive"+n);
        }
        if (n<0) {
            System.out.println("Negative"+n);            
        } else {
            System.out.println("Zero");
        }
    }
    public static void main(String[] args) {
        printPostiveN(12);
        printPostiveN(17);
        printPostiveN(10);
    }
}
