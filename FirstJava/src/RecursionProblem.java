import java.util.Scanner;
public class RecursionProblem {
    //fastest way to get any fibonacci
    static long [] fiboCache;
    static long fastFibonacci(int val){
        if(val <=1){
            return val;
        }
        if(fiboCache[val] != 0){
            return fiboCache[val];
        }
        long nthFibonacciNumber = fastFibonacci(val - 1) + fastFibonacci(val - 2);
        fiboCache[val] = nthFibonacciNumber;
        return nthFibonacciNumber;
    }

    //Get fibonacci by using loop
    //This is also fast like recursion fast method algo system
    static long loopFibo(int num){
        if (num <= 1){
            return num;
        }
        else {
            long a=0, b=1, temp = 0;
            for (int i = 2; i <= num; i++) {
                temp = a+b;
                a = b;
                b = temp;
            }
            return temp;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int fibo = sc.nextInt();
        fiboCache = new long[fibo+1];
        System.out.println("Given number fibonacci is: " + fastFibonacci(fibo));
        System.out.println("Given number fibonacci is: " + loopFibo(fibo));
//        System.out.println("Given number fibonacci is: " + slowFibonacci(fibo));

    }
    //this recursive method takes many times to calculate fibonacci
    //It's a problem but this problem fix a memoization

    static long slowFibonacci (int val){
        if(val <=1){
            return val;
        }
        return slowFibonacci(val - 1) + slowFibonacci(val - 2);
    }

}
