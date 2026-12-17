package dsa_code.ForLoop;

public class FiboacciNumber {
   public static void fiboacciNumber(int n){
    int a=0;
    int b=1;
    for(int i=1;i<=n;i++){
        System.out.println(a+""); 
    int next=a+b;
    a=b;
    b=next;
   }
   
}
public static void main(String[] args) {
    fiboacciNumber(5);
}
}
