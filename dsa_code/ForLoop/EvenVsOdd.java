package dsa_code.ForLoop;

public class EvenVsOdd {
   public static void evenVsOdd(int n){
    int even=0;
    int odd=0;
    for(int i=1;i<=n;i++){
        if(i%2==0){
            even=even+1;
        }
        else{
            odd=odd+1;
        }
    }
    System.out.println("Even"+even);
    System.out.println("Odd"+odd);
   } 
   public static void main(String[] args) {
    evenVsOdd(5);
   }
}
