package dsa_code.ForLoop;

public class PrintElement {
    public static void printElement(){
        
        for(int i=1;i<=20;i++){
            if(i % 2==0){
              System.out.println("Print Element"+i);
        }
        else{
            System.out.println("Odd Number"+i);
        }
    }
}
    public static void main(String[] args) {
        printElement();
    }
    
}
