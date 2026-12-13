public class InsertionSortExample {
    public static void insertionSort(int[] arr){
        for (int i=0;i<=arr.length-1;i++){
            int j=i;
            while(j>0&&arr[j-1]>arr[j]){
                int temp = arr[j-1];
                arr[j-1]=arr[j];
                arr[j]=temp;
                j--;

            }
        }
    }

    public static void main(String[] args) {
        int[] arr=  {5, 3, 8, 2, 1};

        insertionSort(arr);

        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
