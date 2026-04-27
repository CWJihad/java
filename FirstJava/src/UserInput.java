import java.util.Scanner;
public class UserInput {
    public static void main(String[] args) { // shortcut = type main and then enter
        System.out.println("Taking Input From User");   // shortcut = type sout and then enter
        Scanner sc = new Scanner(System.in); // System.in means keyboard input
//        System.out.println("Enter first number: ");
//        int num1 = sc.nextInt();
//        float point1 = sc.nextFloat();
//
//        System.out.println("Enter second number: ");
//        int num2 = sc.nextInt();
//        float point2 = sc.nextFloat();
//
//        int sum = num1 + num2;
//        double pointSum = point1 + point2;
//
//        System.out.println("Integer two numbers summation is");
//        System.out.println(sum);
//
//        System.out.println("Floating point two numbers summation is");
//        System.out.println(pointSum);

//        boolean b1 = sc.hasNextInt(); // to check that user input is integer or not
//        System.out.println(b1);

        String name = sc.next(); // sc.next means just read a single word before any space
        System.out.println(name);
//        String name = sc.nextLine(); // sc.nextLine means it will be read before user enter press
//        System.out.println(name);
    }
}
