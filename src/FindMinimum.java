public class FindMinimum {
    public static int findMin(int[] arr){
        int min = arr[0];

        for(int i=1;i<arr.length;i++){
            if(arr[i]<min){
                min=arr[i];
            }
        }
        return min;
    }

    public static void main(String[] args) {
        int[] arr = {34, 12, 56, 7, 89, 3, 45};

        int result = findMin(arr);

        System.out.println("Minimum Element : "+result);
    }

}
