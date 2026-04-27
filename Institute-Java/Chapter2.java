import java.util.Scanner;
public class Chapter2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        //Conditional Triangle area
        // float a,b,c;
        // System.out.print("Enter first number: ");
        // a = sc.nextInt();
        // System.out.print("Enter first number: ");
        // b = sc.nextInt();
        // System.out.print("Enter first number: ");
        // c = sc.nextInt();
        // if (a+b > c && b+c > a && c+a > b) {
        //     float s = (a+b+c)/2f;
        //     double area = Math.sqrt(s*(s-a)*(s*b)*(s-c));
        //     System.out.println("Triangle area is: " + area);
        // }
        // else{
        //     System.out.println("Triangle area is impossible");
        // }

        //Fibonacci series
        // System.out.print("Enter first n number: ");
        // int a=0,b=1,temp,n = sc.nextInt();
        // System.out.println("Fibonacci Series: ");
        // System.out.print(a+" "+b);
        // for (int i = 2; i <= n; i++) {
        //     temp = a+b;
        //     System.out.print(" "+temp);
        //     a = b;
        //     b = temp;
        // }

        //Get factorial number
        System.out.print("Enter a positive number: ");
        int num = sc.nextInt();
        if (num < 0) {
            System.out.println("Please, enter positive number");
        }
        if (num == 0 || num == 1) {
            num = 1;
            System.out.println(num + " number factorial is: " + num);
        }
        else {
            int fact = 1;
            for (int i = 2; i <= num; i++) {
                fact = fact*i;
            }
            System.out.println(num +" number factorial is: "+ fact);
        }

        //get roots Quadratic
        int a,b,c,d;

        System.out.print("Enter first number: ");
        a=sc.nextInt();
        System.out.print("Enter first number: ");
        b=sc.nextInt();
        System.out.print("Enter first number: ");
        c=sc.nextInt();
        d = b*b - 4*a*c;

        if (d > 0) {
            float x1,x2;
            x1 = (float)(-b + Math.sqrt(d))/2*a;
            x2 = (float)(-b - Math.sqrt(d))/2*a;
            System.out.println("Roots are : "+x1+","+x2);
        }
        else if (d == 0) {
            int x;
            x = -b/(2*a);
            System.out.println("Root is: "+x);
        }
        else{
            System.out.println("The Roots are imaginary");
        }
        sc.close();

    }
}
