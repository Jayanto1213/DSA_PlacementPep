public class InsertionSortShiftingApproch {
    public static void shiftingInsertionSort(int[] arr){
        for (int i=0;i<=arr.length-1;i++){
            int key = arr[i];
            int j=i-1;
            while (j>=0 && arr[j]>key){
                arr[j+1]=arr[j];

                j--;

            }
            arr[j+1]=key;
        }
    }

    public static void main(String[] args) {
        int[] arr= {5, 3, 8, 2};

        shiftingInsertionSort(arr);
        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
