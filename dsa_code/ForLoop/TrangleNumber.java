package dsa_code.ForLoop;

public class TrangleNumber {
 public static void tringleNumber(int n){
    for(int i=1;i<=n;i++){
        for(int j=1;j<=i;j++){
System.out.print(j+ " ");
        }
        
    
    System.out.println();
    }
 }  
 public static void main(String[] args) {
    tringleNumber(4);
 } 
}
