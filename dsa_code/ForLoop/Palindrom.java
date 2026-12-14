package dsa_code.ForLoop;

public class Palindrom {
   public static void palindrom(int n){
    int originl=n;
    int rev=0;
    while(n>0){
        int digit=n%10;
        rev=rev*10+digit;
        n=n/10;
    }
        if(originl==rev){
            System.out.println("Plandrom");
        }
        else{
            System.out.println("Not Plandrom");
        }
    
   } 
   public static void main(String[] args) {
    palindrom(1221);
    palindrom(1223);
   }
}
