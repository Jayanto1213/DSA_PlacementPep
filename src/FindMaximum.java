public class FindMaximum {
    public static void main(String[] args) {
        int[] arr= {12, 45, 7, 89, 23, 56};

        int result =findMax(arr);

        if(result != -1){
            System.out.println("Maximum Element : "+result);
        }
        else {
            System.out.println("not found");
        }


    }

    public static int findMax(int[] arr){
        int max =arr[0];

        for (int i=0;i<arr.length;i++){
            if(arr[i]>max){
                max=arr[i];

            }
        }
        return max;
    }
}
