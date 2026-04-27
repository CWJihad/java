import java.util.Scanner;
public class Do_WhileLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int a = 0;
        //While loop at first check condition then execute code
//        while (a < 5){
//            System.out.println(a);
//            a++;
//        }

        // Do-While loop at first execute give code then check condition
        //It's loop guaranteed that at least execute once
//        int b = 10;
//        do {
//            System.out.println(b);
//            b++;
//        }
//        while (b < 5);

        //Quick Quiz: Write a program to print first n natural numbers using do-while loop
        System.out.print("Enter last number to print: ");
        int n = sc.nextInt();
        int j = 1;
        do {
            System.out.println(j);
            j++;
        }
        while (j <= n);
    }
}
