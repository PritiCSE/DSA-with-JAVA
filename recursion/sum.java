public class sum{
    public static int natSum(int n){
        if(n==1){
            return 1;
        }
        int sum=natSum(n-1);
        return sum+n;
    }
    public static void main(String[] args) {
        int n=5;
        System.out.println(natSum(n));
    }
}