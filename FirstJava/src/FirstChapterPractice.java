import java.util.Scanner;
public class FirstChapterPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        System.out.println("Question1: Write a program to calculate CGPA using marks of three subjects out of 100");
//        int sub1 = 45;
//        int sub2 = 95;
//        int sub3 = 48;
//        float sum = (sub1 + sub2 + sub3);
//        float cgpa = sum/30; // cgpa formula of subject marks out of 100 = sum given sub/(total sub*10)
//        System.out.println(cgpa);

//        System.out.println("Question2: Write a program that ask username and print this 'Hello <user_name>, have a good day!' ");
//        System.out.println("What is your name");
//        String name = sc.nextLine();
//        System.out.println("Hello " + name + ", have a good day!");

//        System.out.println("Question3: Write a program to convert kilometers to miles");
//        int km = 170;
//        float kmToMiles = km*0.62f;
//        System.out.println("KiloMeters to Miles is");
//        System.out.println(kmToMiles);
        
        System.out.println("Question4: Write a program to detect user given number is integer or not");
        System.out.println("Input a number");
        System.out.println("Is user given number is integer? " + sc.hasNextInt());
    }
}
