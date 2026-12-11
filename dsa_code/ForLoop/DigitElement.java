package dsa_code.ForLoop;

public class DigitElement {
    public static void digitElement(int n){
        while(n>0){
int digit=n%10;
n=n/10;
System.out.println("Digital"+digit);
        }
        
    }
    public static void main(String[] args) {
        digitElement(1234);
        

    }
}
