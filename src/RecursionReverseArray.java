public class RecursionReverseArray {
    public static void reverseArray(int[] arr,int start, int end){

        //base condition
        if(start>=end){
            return ;
        }

        //Swapping
        int temp =arr[start];
        arr[start]=arr[end];
        arr[end]=temp;

        //recursive call
        reverseArray(arr,start+1,end-1);

    }

    public static void main(String[] args) {

        int[] arr = {10, 20, 30, 40, 50};

        reverseArray(arr,0,arr.length-1);
        for(int num :arr){
            System.out.print(num+" ");
        }

    }
}
