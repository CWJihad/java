import java.util.Scanner;
public class LoopPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Problem 1: Draw star pattern
//        int n = 4;
//        for (int i=n; i>0; i--){
//            for (int j = 0; j<i; j++){
//
//                System.out.print("*");
//            }
//            System.out.print("\n");
//        }

        //Problem 2: sum first even n numbers
//        int sum = 0;
//        int n = 3;
//        for (int i=0; i<n; i++){
//            sum = sum + 2*i;
//        }
//        System.out.println("Sum of first "+n+" even number is: " + sum);
//        first 3 even numbers are: 0 2 4 sum = 6;

        //pov2 with while loop
//        int i =0;
//        while(i < n){
//            sum = sum + i*2;
//            i++;
//        }
//        System.out.println("Sum of first "+n+" even number is: " + sum);

        // pov3: print multiplication table of a given number n;
//        int n = 5;
//        for (int i=1; i<=10; i++) {
////            System.out.println(n+" X "+i+" = "+n*i);
////            or you can do another way check below
//            System.out.printf("%d X %d = %d\n", n, i, n * i); // %d = integer
//        }

        // pov4: print multiplication table of 10 in reverse order
//        int n,i;
//        n=10;
//        i=10;
//        while (i>0){
//            System.out.printf("%d X %d = %d\n",n,i,n*i);
////            System.out.println(n+" X "+i+" = "+n*i);
//            i--;
//        }

        // pov5: find factorial of a given number
//        System.out.print("Enter a positive number: ");
//        int num = sc.nextInt();
//        if (num < 0) {
//            System.out.println("Please, enter positive number");
//        }
//        if (num == 0 || num == 1) {
//            num = 1;
//            System.out.println(num + " number factorial is: " + num);
//        }
//        else {
//            int fact = 1;
//            for (int i = 2; i <= num; i++) {
//                fact = fact*i;
//            }
//            System.out.println(num +" number factorial is: "+ fact);
//        }

        //pov5: solve with while loop
//        System.out.print("Enter a positive number: ");
//        int num = sc.nextInt();
//        if (num < 0) {
//            System.out.println("Please, enter positive number");
//        }
//        if (num == 0 || num == 1) {
//            num = 1;
//            System.out.println(num + " number factorial is: " + num);
//        }
//        else {
//            int i = 2;
//            int fact = 1;
//            while (i <= num) {
//                fact = fact*i;
//                i++;
//            }
//            System.out.println(num +" number factorial is: "+ fact);
//        }

        //pov9: calculate the sum of the numbers accruing in the multiplication table of 8
//        int n=8,i=1,sum=0;
//        while (i<=10) {
////            sum = sum+n*i;
////            or
//            sum += n*i;
//            i++;
//        }
//        System.out.println("8 multiplication table summation is: " + sum);
        
    }
}
