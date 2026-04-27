import java.util.Scanner;
public class If_Else_SwitchCasePractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        //What will be the output of this program
//        int a = 10;
//        if (a == 11){
//            System.out.println("I am 11");
//        }
//        else {
//            System.out.println("I am not 11");
//        }

//        /* Write a program to find out whether a student is pass or fail
//         If it requires total 40% and at least 33% in each subject to pass
//         Assume 3 subjects and total marks as an input from the user */
//
//        System.out.println("Enter 3 subjects marks out of 100");
//        System.out.print("Enter your marks in Python: ");
//        byte sub1= sc.nextByte();
//        System.out.print("Enter your marks in Java: ");
//        byte sub2= sc.nextByte();
//        System.out.print("Enter your marks in C++: ");
//        byte sub3= sc.nextByte();
//
//        int totalMarks = sub1 + sub2 + sub3;
//        float avg = totalMarks/3.0f;
//
//        System.out.println("Your Total Marks Percentage is: " + avg);
//        if (avg >= 40 && sub1 >= 33 && sub2>= 33 && sub3 >= 33){
//            System.out.println("Congratulation, You have been passed");
//        }
//        else {
//            System.out.println("\nSorry, You have been failed.\nTry next time, best of luck!");
//        }

        /* Calculate income tax paid by an employee to the government as per the slaps mentioned blows:
        Income Slaps            tax
        2.5 L - 5.00 L          5%
        5.0 l - 10.0 L          20%
        Above   10.0 L          30%
        L = Lakhs
        Note that there is no tax below 2.5L. Take input amount as an input from the user.  */

//        float tax = 0;
//        System.out.print("Enter your income: ");
//        float income = sc.nextFloat();
//
//        if(income < 2.5){
//            System.out.println("Your annual income is: " + income + "Lakhs\nIt's too low. So, You don't need to give any tax to the government!");
//            tax = tax + 0;
//        }
//
//        else if (income >= 2.5 && income <= 5){
//            System.out.println("Your annual income is: " + income + "Lakhs\nSo, You should paid 5% tax to the government");
//            tax = income*(5/100f);
//            System.out.println("Your tax amount is: " + tax + "Lakhs");
//        }
//        else if (income >= 5 && income <= 10){
//            System.out.println("Your annual income is: " + income + "\nSo, You should paid 20% tax to the government");
//            tax = income*(20/100f);
//            System.out.println("Your tax amount is: " + tax + "Lakhs");
//        }
//        else {
//            System.out.println(" Your annual income is: " + income + "\nYou should paid 30% tax to the government");
//            tax = income*(30/100f);
//            System.out.println("Your tax amount is: " + tax + "Lakhs");
//        }

        /* Write a java program to find out the day of the week given the number
            [ example: 1 for Monday, 2 for Tuesday .... and So on! ] by using switch case
         */

//        System.out.print("Enter 1-7 number to get day: ");
//        int dayNumber = sc.nextInt();
//
//        switch (dayNumber) {
//            case 1 -> System.out.println("Monday");
//            case 2 -> System.out.println("Tuesday");
//            case 3 -> System.out.println("Wednesday");
//            case 4 -> System.out.println("Thursday");
//            case 5 -> System.out.println("Friday");
//            case 6 -> System.out.println("Saturday");
//            case 7 -> System.out.println("Sunday");
//        }
//
//        switch (dayNumber){
//            case 1:
//                System.out.println("Monday");
//                break;
//        }

        /* Write a Java program to find whether
            a year entered by the user is a leap year or not
         */

//        System.out.print("Enter to check leap year: ");
//        int year = sc.nextInt();
//        int leapYear = year%4;
//        if (leapYear == 0){
//            System.out.println(year + " year is Leap Year!");
//        }
//        else {
//            System.out.println(year + " year is not Leap Year!");
//        }

        /* Write a program to find out the type of website from the Url
            .com --> Commercial Website
            .org --> Organization Website
            .bd  --> Bangladeshi Website
          By using switch case
         */

        System.out.print("Enter your website type: ");
        String type = sc.next();

        if (type.endsWith(".com")){
            System.out.println("This is an commercial website");
        }
        else if (type.endsWith(".org")){
            System.out.println("This is an organization website");
        }
        else if (type.endsWith(".bd")){
            System.out.println("This is an bangladeshi website");
        }
    }
}
