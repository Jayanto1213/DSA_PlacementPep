public class RecursionPractice3 {
    public static int sumOfArray(int[] arr, int index){
        if(index==arr.length){
            return 0;
        }
        // recursive phase
//        System.out.print(arr[index]+" ");

        //recursive call
       // return arr[index]+sumOfArray(arr,index+1);


        int sum =arr[index]+sumOfArray(arr,index+1);
        //returning phase
        System.out.println(arr[index]);

        return sum;

    }

    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 10};

        int sum = sumOfArray(arr,0);

        System.out.println("sum : "+sum);
    }
}
