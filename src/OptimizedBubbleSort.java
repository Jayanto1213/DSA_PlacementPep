public class OptimizedBubbleSort {
    public static void optimizedBubble(int[] arr){

        for (int i=arr.length-1;i>=0;i--){
            boolean swapped= false;
            for (int j=0;j<=i-1;j++){
                if (arr[j]>arr[j+1]){
                    int temp = arr[j+1];
                    arr[j+1]= arr[j];
                    arr[j]=temp;

                    swapped=true;

                }
            }
            if(swapped==false){
                break;
            }
        }
    }

    public static void main(String[] args) {
        int[] arr={1, 2, 3,6, 4, 5};

        optimizedBubble(arr);

        for (int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }
}
