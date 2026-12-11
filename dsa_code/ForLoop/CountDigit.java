package dsa_code.ForLoop;

public class CountDigit {
    public static void countDigit(int n){
        int count=0;
        while(n>0){
            n=n/10;
          count++;
         
        } 
        System.out.println("Digit"+count);
    }
    public static void main(String[] args) {
        countDigit(58967);
    }
}
