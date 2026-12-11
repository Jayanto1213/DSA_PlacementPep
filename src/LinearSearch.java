public class LinearSearch {
    public static int search(int[] arr,int target){
        for (int i= 0;i<arr.length;i++){
            if (arr[i]==target){
                return i;
            }
        }
        return -1;
    }
    public static void main(String[] args) {

        int[] arr = {12,23,34,45,56};
        int target = 34;

        int result = search(arr,target);

        if(result != -1){
            System.out.println("Element found at Index : "+result);

        }
        else {
            System.out.println("Element not found");
        }

    }
}
