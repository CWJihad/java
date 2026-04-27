import java.util.Scanner;

public class Chapter4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Check input number even or odd check

        // System.out.println("Check Even or Odd");
        // System.out.print("Enter a number: ");
        // int num = sc.nextInt();
        // if (num % 2 == 0) {
        // System.out.println(num + " is even number.");
        // }
        // else {
        // System.out.println(num + " is odd number.");
        // }

        // Check input number positive or negative

        // System.out.println("Check positive or negative");
        // System.out.print("Enter a number: ");
        // int num1 = sc.nextInt();
        // if (num1 == 0) {
        // System.out.println("Zero is not positive or negative");
        // }
        // else if (num1 > 0) {
        // System.out.println(num1 + " is positive number");
        // }
        // else{
        // System.out.println(num1 + " is negative");
        // }

        // Grade calculation by using switch case
        System.out.println("Check your grade");
        System.out.print("Enter your marks out of 100: ");
        int marks = sc.nextInt();
        switch (marks/10) { //Marks divided by 10 . causes I entered integer if any
        // number divided output will came 0-10 under. In this reasons, I can easily
        // find my grade
        case 10,9,8:
        System.out.println("Your grade is A+");
        break;

        case 7:
        System.out.println("Your grade is A");
        break;

        case 6:
        System.out.println("Your grade is B");
        break;

        case 5:
        System.out.println("Your grade is C");
        break;

        case 4:
        System.out.println("Your grade is D");
        break;

        default:
        System.out.println("Your grade is F");
        break;
        }

        // first N number summation
        // System.out.print("Enter N number for summation 0 to N : ");
        // int n = sc.nextInt();
        // int sum = 0;

        // for (int i = 0; i <= n; i++) {
        // sum = sum + i;
        // System.out.println("\t"+i+"\t");
        // }
        // System.out.println("\t+");
        // System.out.println("__________________\n\t"+sum);
        // System.out.println("0-"+n+" numbers summation is: "+sum);

        // Fibonacci series
        // System.out.print("Enter first n number: ");
        // int a = 0, b = 1, temp, n = sc.nextInt();
        // System.out.println("Fibonacci Series: ");
        // System.out.print(a + "+" + b);
        // for (int i = 2; i <= n; i++) {
        //     temp = a + b;
        //     System.out.print("+" + temp);
        //     a = b;
        //     b = temp;
        // }

        // FIXME: 0-n numbers prime number series
        System.out.print("Enter N number: ");
        int limit = sc.nextInt();

        System.out.println("Prime numbers between 0 and " + limit + " :");

        for (int num = 2; num <= limit; num++) {
            boolean isPrime = true; // Assume the number is prime

        // Check if the number is divisible by any number from 2 to num-1
        for (int i = 2; i < num; i++) {
            if (num % i == 0) { // If num is divisible by i, it's not a prime number
                isPrime = false;
                break;
                }
            }

            if (isPrime) {
                System.out.print(num + " ");
            }
        }

        // TODO: Input number is prime or not
        // System.out.println("Check prime or not");
        // System.out.print("Enter a number: ");
        // int number = sc.nextInt();
        // boolean prime = true;
        // for (int i = 2; i < number; i++) {
        //     if (number%i == 0) {
        //         prime = false;
        //         break;
        //     }
        // }
        // if (prime) {
        //     System.out.println(number + " is prime number");
        // }
        // else{
        //     System.out.println(number + " is not prime number");
        // }
        sc.close();
    }
}
