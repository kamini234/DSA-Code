package CollectionFramworkpracticeQuestionInterviwe;

public class LargestNu {
    

    public static int findLargest(int[] arr) {

        int max = arr[0];

        for(int i = 1; i < arr.length; i++) {

            // Write your logic here
        if(arr[i]<max){
            max=arr[i];
        }    

        }

        return max;
    }

    public static void main(String[] args) {

        int[] arr = {12, 45, 7, 89, 23, 56};

        int result = findLargest(arr);

        System.out.println(result);
    }
}

