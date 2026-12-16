package dsa_code.ForLoop;

public class PrimeNumber {
    public static void primeNumber(int n){
        int pri=0;
        for(int i=1;i<=n;i++){
            if(n%i==0){
           pri++;
          
        }
    }
    if(pri==2){
        System.out.println("Prime Number");
    }
    else{
        System.out.println("None Prime Number");
    }
    }
    public static void main(String[] args) {
        primeNumber(7);
        primeNumber(12);
    }
}
