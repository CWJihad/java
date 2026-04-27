import java.util.Scanner;
public class ForLoop {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        for (int i = 1; i <=10; i++){
//            System.out.println(i);
//        }

        //Quick Quiz: Write a program to print first n odd numbers using a for loop
//        System.out.print("Enter number to print first n odd numbers: ");
//        int n = sc.nextInt();
//        for (int i = 0; i < n; i++){
//            System.out.println(i+1 + "no.\t"+( 2*i +1));
//        }
//        //Another way for solving the quick quiz
//        System.out.println("Another way");
//        for (int i= 0; i < n ; i++){
//            if (i%2 != 0){
//                System.out.println("Odd number: " + i);
//            }
//        }

//        //Decrement way for loop access
//        for (int i= 5; i>0 ; i--){
//            System.out.println(i);
//        }

//        Quick Quiz: Write a program to print first n natural numbers in reverse order
        System.out.print("Enter last number for reverse order: ");
        int userN = sc.nextInt();
        System.out.println("Reverse ordered number to " + userN + "-1 are: ");
        for (int i = userN; i != 0; i--){
            System.out.println(i);
        }

    }
}
