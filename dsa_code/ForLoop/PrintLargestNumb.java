package dsa_code.ForLoop;

public class PrintLargestNumb {
  public static void printLargestN(int a,int b){
    if(a>b){
        System.out.println("Largest Number"+a);
    }
    if (b<a) {
System.out.println("Largest Number"+b);        
    } else {
        System.out.println("Both are Equal");
    }
  } 
  public static void main(String[] args) {
    printLargestN(10, 02);
    printLargestN(3, 22);
    printLargestN(30, 011);
  } 
}
