import java.util.Vector;

public class MergeSort {
    static void merge(int[] arr,int low, int mid, int high){

        Vector<Integer> temp =new Vector<>();

        int left =low;
        int right =mid+1;

        while(left<=mid && right<=high){
            if (arr[left]<=arr[right]){
                temp.add(arr[left]);

                left++;
            }
            else {
                temp.add(arr[right]);

                right++;
            }
        }
        while(left<=mid){
            temp.add(arr[left]);

            left++;
        }
        while(right<=high){
            temp.add(arr[right]);

            right++;
        }
        for(int i=low;i<=high;i++){
            arr[i]=temp.get(i-low);
        }
    }

    static void mergeSort(int[] arr, int low, int high ){

        if(low>=high){
            return;
        }
         int mid = (low+high)/2;
        mergeSort(arr,low,mid);
        mergeSort(arr,mid+1,high);
        merge(arr,low,mid,high);
    }
    public int[] sortArray(int[] nums){
        mergeSort(nums,0,nums.length-1);

        return nums;
    }

    public static void main(String[] args) {
        int[] nums = {12, 5, 9, 1, 15, 3, 8};

        mergeSort(nums,0,nums.length-1);
        System.out.println("Sorted array");

        for(int arr :nums){
            System.out.print(arr+" ");
        }
    }
}



