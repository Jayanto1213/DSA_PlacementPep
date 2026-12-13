public class RecursionPractice1 {
    public static int sumOf(int n){
        if (n==0){
            return 0;
        }
//        System.out.println(n);
        return n + sumOf(n-1);
    }
    public static void main(String[] args) {
        System.out.println(sumOf(5));
    }
}
