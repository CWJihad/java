import java.util.Scanner;

public class ReverseOrder {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Numbers arrange with reverse order using do while
        int num, res, div;
        System.out.print("Enter a positive number: ");
        num = sc.nextInt();
        if (num < 0) {
            System.out.println("Error: Wrong Input!!!");
        } else {
            
            System.out.print("\nReverse Order: ");
            do {
                res = num % 10;
                System.out.print(res);
                div = num / 10;
                num = div;
            } while (num != 0);
        }
        sc.close();
    }
}
