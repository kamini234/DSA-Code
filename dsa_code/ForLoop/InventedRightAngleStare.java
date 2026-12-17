package dsa_code.ForLoop;

public class InventedRightAngleStare {
    public static void rightAngleStar(int n){

for(int i=n;i>=1;i--){
    for(int j=1;j<=i;j++){
    System.out.print("* ");
}
System.out.println();
    }
}
    public static void main(String[] args) {
        
      rightAngleStar(4);  
    }
}
