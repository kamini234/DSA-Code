package dsa_code.ForLoop;

public class SumDigit {
   public static void sumDigit(int n){
    int sum=0;
    while(n>0){
        int digit=n%10;
      sum=sum+digit;
      n=n/10;
    }
    System.out.println("Sum Digit"+sum);
   } 
   public static void main(String[] args) {
    sumDigit(1234);
   }
}
