package dsa_code.ForLoop;

public class Armstrong {
public static void armstrong(int n){
    int original=n;
    int sum=0;
    while(n>0){
        int digit =n%10;
        sum=sum+(digit*digit*digit);
        n=n/10;
        
    }
    if(original==sum){
        System.out.println("Amstrong Number");
    }
    else{
        System.out.println("Not Amstrong Number");
    }
    
}
public static void main(String[] args) {
    armstrong(153);
    armstrong(123);
}
}    

