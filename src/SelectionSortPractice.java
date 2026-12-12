public class SelectionSortPractice {
    public static void selectionSort(int[] arr){
        for (int i=0;i<arr.length-1;i++){
           int min =i;
           for (int j=i+1;j<arr.length;j++){
               if (arr[j]<arr[min]){
                   min =j;
               }
           }
            int temp = arr[min]; //temp = min=index 5, value =1;
            arr[min]=arr[i]; //(arr[5] value =1) = (arr[0] ,value =15);
            arr[i]=temp; //)arr[0], value = 15) =(temp = value 1, then arr[0] becomes 1;;
        }
    }

    public static void main(String[] args) {
        int[] arr=  {15, 7, 12, 3, 9, 1};

        selectionSort(arr);

        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
