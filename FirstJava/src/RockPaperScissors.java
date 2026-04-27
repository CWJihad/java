import java.util.Scanner;
import java.util.Random;
public class RockPaperScissors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        // Second Exercise
        System.out.println("This is rock, paper and scissors game!\n\t\tBetween you and computer!\nlet's see who will win!!");
        System.out.print("\nEnter how much times you want to play.\nBut it should be between 1-5.\nEnter: ");
        byte times =sc.nextByte();
        int i = 0;
        if (times == 0){
            System.out.println("\nYour entered " + times +" Times.\n\tIt's mean you don't want to play.\nNo, Problem! thanks for using my Java Program!");
        }
        else if (times < 6){
            while (i < times ){
                int com = rand.nextInt(3);
                System.out.print("\n0 for Rock\n1 for Paper\n2 Scissors\nEnter your choice 0-2: ");
                int user = sc.nextInt();
                if (user == 0 || user == 1 || user ==2){
                    if (user == 0 && com == 2){
                        System.out.println("\nYou choose Rock and Computer choose Scissors\nCongratulation! You won!");
                    }
                    else if (user == 1 && com == 0){
                        System.out.println("\nYou choose Paper and Computer choose Rock\nCongratulation! You won!");
                    }
                    else if (user == 2 && com == 1){
                        System.out.println("\nYou choose Scissors and Computer choose Paper\nCongratulation! You won!");
                    }
                    else {
                        System.out.println("\nAlas! You Lose\n\tTry, Next Time!");
                    }
                    i = i + 1;
                }
                else {
                    System.out.println("Your entered your choice out of the give range 0-2\n\tPlease, try again under the range!!");
                }
            }
        }

    }
}
