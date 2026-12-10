package dsa_code.ForLoop;

public class SumNum {
  public static void sumNumber(int n){
    int sum =0;
    for(int i=1;i<=n;i++){
        sum=sum +i;
       
    }
    System.out.println("Total Sum"+sum);
  }  
  public static void main(String[] args) {
    sumNumber(5);
    
  }
}
