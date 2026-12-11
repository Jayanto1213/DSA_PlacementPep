public class SecondLargest {
    public static int findSecondLargest(int[] arr){
        int largest=Integer.MIN_VALUE;
        int secondLargest=Integer.MIN_VALUE;

        for (int i=0;i<arr.length;i++){
            if (arr[i]>largest){
                secondLargest=largest;
                largest=arr[i];
            }
            if (arr[i]<largest&&arr[i]>secondLargest){

                secondLargest=arr[i];
            }
        }
        return secondLargest;

    }

    public static void main(String[] args) {
        int[] arr =  {12, 35, 1, 10, 34, 1};

        int result = findSecondLargest(arr);

        System.out.println("Second Largest : "+result);
    }

}
