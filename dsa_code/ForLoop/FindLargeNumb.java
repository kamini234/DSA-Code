package dsa_code.ForLoop;

public class FindLargeNumb {
  public static void findLargeNumber(int n){
   int max=0;
   while(n>0){
    int digit=n%10;
    if(digit>max){
        max=digit;
    }
    n=n/10;
   }
   System.out.println("Largest Number"+max);
  } 
  public static void main(String[] args) {
    findLargeNumber(39274);
  } 
}
