public class ot5{
    public static void main(String[] args) {
        
    }
    public int fib(int n) {
        int first = 0;
        int sum = 0;
        int second = 1;
        if(n==1){
            return 1;
        }
        while(n>1){
            sum =first +second;
            first = second;
            second = sum;
            n--;
        }
        return sum;
    }
}