//Recursion is the way to call a method own self

public class Recursion {
    static void sayHi(int count) {
        System.out.println("Hi!");
        if (count <= 1) {
            return;
        }
        sayHi(count - 1);
    }

    static int factorial(int n) {
        if (n == 0 || n == 1) {
            return 1;
        }
        return n * factorial(n - 1);
    }

    public static void main(String[] args) {
//        sayHi(4);
        int fact = 4;
//        System.out.println("The factorial number is: " + factorial(fact));

    }
}
