package dsa_code.ForLoop;
class CountNumber{
public static void countNumber(int n){
    int count=0;
    for(int i=1;i<=n;i++){
        if(i%3==0){
            count=count+1;
        
        count++;
        }
    }

    System.out.println("Count"+count);
}
public static void main(String[] args) {
    countNumber(20);
}

}