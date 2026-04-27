import java.util.Scanner;
public class Strings {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String name = new String("Jihad is a software engineer");
        System.out.println(name);
        String nam = "Hasan";
        System.out.println("His elder brother name is: "+nam);
        int a = 6;
        float b =5.6454f;
        // %d = int, double and %f = float and %c = character and %s = string
        System.out.printf("The value of a is %d and value of b is %8.2f",a,b); // %.numberf it means how much number you will give '.' after that long digit will count like float =62.2446243 then %.4f =62.2446 output
        System.out.format("\nThe value of a is %d and value of b is %6.2f",a,b); // %numberf it means how much number you entered before 'f' that much digit space will output show like float =65.4 then %6f =   65.4
//        System.out.println("\nWhat is your name?");
//        String st = sc.nextLine();
//        System.out.println(st);

    }
}
