package dsa_code.ForLoop;

public class ReverseNumber {
   public static void reverseNumber(int n){
int rev=0;
while(n>0){
    int digit=n%10;
    rev=rev*10+digit;
    n=n/10;
}
System.out.println("Reverse"+rev);
   } 
   public static void main(String[] args) {
    reverseNumber(123456);
   }
}
