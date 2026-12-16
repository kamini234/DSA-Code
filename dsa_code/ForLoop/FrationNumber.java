package dsa_code.ForLoop;

public class FrationNumber {
    public static void frationNumber(int n){
        for(int i=1;i<=12;i++){
            if(n%i==0){
                System.out.println("Frctors"+i);
            }
        }
    }
    public static void main(String[] args) {
        frationNumber(12);
    }
}
