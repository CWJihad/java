import java.util.Scanner;
public class MethodPractice {
//    Pov 1: print multiplication table of n number by using method
    static void multiplicationTable(int n){
        for (int i = 1; i <= 10; i++) {
            System.out.printf("%d X %d = %d\n" , n , i , n*i);
        }
    }
//    Pov 2: print the following pattern by using method
   /*  when n = 4
            *
            **
            ***
            ****
    */
    static void pattern1(int n){
        for (int i = 1; i <= n; i++) {
            for (int j = 1 ; j <= i ; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
//    Pov 3: By using recursive function to calculate sum of first n natural numbers
    static int summation(int n){
        if (n==1){
            return n;
        }
        return n + summation(n-1);
    }
//    Pov 4: print the following pattern by using a function
    /*  when n = 4
            ****
            ***
            **
            *
     */
    static void pattern2(int n){
        for (int i = n; i >= 1 ; i--) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
//    Pov 5: print n number of fibonacci by using a function
    static long fibonacci(int n){
        if (n == 0 || n == 1){
            return n;
        }
        if ( arr[n] != 0){
            return arr[n];
        }
        long nthFibonacci = fibonacci(n-1) + fibonacci(n-2);
        arr[n] = nthFibonacci;
        return nthFibonacci;
    }
//    Pov 6: find average of a set of numbers passed as arguments
    static float average(int ...arr){
        float sum = 0;
        int size = arr.length;
//        for ( int element : arr){
//            sum += element;
//        }
        for (int i = 0; i < arr.length; i++) {
            sum+= arr[i];
        }
        float avg = sum/size;
        return avg;
    }

//    Pov 7: print patterns as like pov 4 by using recursion
    static void patter1_recursion(int n){
        if (n != 0){
            for (int i = 1; i <= n ; i++) {
                System.out.print("*");
            }
            System.out.println();
            patter1_recursion(n-1);
        }
    }
//    Pov 8: print patterns as like pov 4 by using recursion
    static void patter2_recursion(int n){
        if (n != 0){
            patter2_recursion(n-1);
            for (int i = 1; i <= n ; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
//    Pov 9: convert Celsius to Fahrenheit temperature
    static float fahrenheit(int c){
//        (f-32)/9 = c/5
//                f = (c*9)/5+32;
        float f = c*(9f/5)+32;
        return f;
    }
//    pov 10: sum first n natural number by using iterative approach
    static int addition(int n){
    /*
      int sum = 0;
      for(int i = 1; i <= n ; i++){
          sum += i;
      }
    */

        int sum = (n*(n+1))/2; //Simple math formula to add first n number
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
//        multiplicationTable(4);

//        pattern1(4);

//        int sum = summation(10000);
//        System.out.println("The summation is: " + sum);

//        pattern2(4);

/*        System.out.print("Enter n number to get fibonacci: ");
        int nth = sc.nextInt();
        arr = new long[nth+1];
        long fibo = fibonacci(nth);
        System.out.println("Given number fibonacci is: " + fibo);
 */

//        System.out.println("Variables arguments average is: " + average(1,2,3,4));

//        patter1_recursion(4);
//
//        patter2_recursion(4);

//        System.out.print("Enter Celsius temperature: ");
//        int cel = sc.nextInt();
//        System.out.printf("%d celsius equal %.2f fahrenheit",cel,fahrenheit(cel));

//        System.out.print("Enter first n number for addition: ");
//        int num = sc.nextInt();
//        System.out.println("The summation of 0-"+num+" number is: " + addition(num));






    }
    static long[] arr;
}
