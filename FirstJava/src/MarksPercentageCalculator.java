import java.util.Scanner;
public class MarksPercentageCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //First exercise
        System.out.println("Enter your subjects marks");

        System.out.println("1st subject mark is");
        int sub1 = sc.nextInt();
        System.out.println("2nd subject mark is");
        int sub2 = sc.nextInt();
        System.out.println("3rd subject mark is");
        int sub3 = sc.nextInt();
        System.out.println("4th subject mark is");
        int sub4 = sc.nextInt();
        System.out.println("5th subject mark is");
        int sub5 = sc.nextInt();

        float markSum = sub1 + sub2 + sub3 + sub4 + sub5;
        float markPercentage = ((markSum/500)*100);

        System.out.println("The percentage of marks is");
        System.out.println(markPercentage);
    }
}
