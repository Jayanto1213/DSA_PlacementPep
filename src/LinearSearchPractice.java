public class LinearSearchPractice {
    public static void main(String[] args) {
        int []arr= {5,12,18,25,35,45};
        int target= 25;
        int result =search(arr,target);

        if(result != -1){
            System.out.println("Target is in index : "+result);
        }
        else {
            System.out.println("Not found");
        }

    }
    public static int search(int arr[],int target){
        for (int i=0;i<arr.length;i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }
}
