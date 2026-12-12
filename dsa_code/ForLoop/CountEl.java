package dsa_code.ForLoop;

public class CountEl {
    public static void countElement(int n){
        int count =0;
        while(n>0){
         int digit=n%10;
         if(digit%2==0){
            count++;
         }
         n=n/10;
        }
        System.out.println("Even Digit count:"+count);
    }
    public static void main(String[] args) {
        countElement(48275);
    }
}
