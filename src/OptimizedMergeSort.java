public class OptimizedMergeSort {
    public int[] sortArray(int[] nums){
        if (nums.length<=1){
            return nums;
        }
        int[] temp =new int[nums.length];

        mergeSort(nums,0,nums.length-1,temp);
        return nums;
    }
   static void mergeSort(int[] arr,int low,int high,int[]temp){
        if(low>=high){
            return;
        }
        int mid =low+(high-low)/2;

        mergeSort(arr,low,mid,temp);
        mergeSort(arr,mid+1,high,temp);

        merge(arr,low,mid,high,temp);

    }
    static void merge(int[] arr,int low,int mid,int high,int[]temp){
        int left =low;
        int right=mid+1;
        int k= low; //copy the values into temp

        while (left<=mid && right<=high){
            if (arr[left]<=arr[right]){
                temp[k]=arr[left];

                left++;
                k++;
            }
            else {
                temp[k]=arr[right];

                right++;
                k++;
            }
        }
        while (left<=mid){
            temp[k]=arr[left];

            left++;
            k++;
        }
        while(right<=high){
            temp[k]=arr[right];

            right++;
            k++;
        }
        for(int i=low;i<=high;i++){
            arr[i]=temp[i];
        }
    }

    public static void main(String[] args) {
        int[] arr ={2,3,4,1,2,1,5,6,4,5,8,3};

        int[] temp = new int[arr.length];

        mergeSort(arr,0,arr.length-1,temp);

        System.out.println("Sorted array : ");
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
