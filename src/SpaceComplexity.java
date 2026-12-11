public class SpaceComplexity {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int target = 50;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==target){
                System.out.println("found");
                break;
            }
        }
        System.out.println("worst case secerio is O(n)");
        System.out.println("avg case O(n)");
        System.out.println("best case O(1)");
    }
}
//Linear Search to check the element one by on to found the target
//worst case secerio is O(n)
//avg case O(n)
//best case O(1)
