import java.util.Scanner;
public class ConditionalSwitchCase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        // int age matching switch case
//        System.out.print("Enter your age: ");
//        int age = sc.nextInt();
//
//        switch (age){
//            case 18:
//                System.out.println("You are going to become a adult!");
//                break;
//            case 23 :
//                System.out.println("You are going to join a Job!");
//                break;
//            case 60:
//                System.out.println("You are going to get retried!");
//                break;
//            default:
//                System.out.println("Enjoy your life!");
//        }

//        // letter matching switch case
//        System.out.print("Enter anyone of Jihad's family member name: ");
//        String name = sc.next();
//
//        switch (name){
//            case "Alamgir":
//                System.out.println(name + ", is Jihad's father!");
//                break;
//            case "Aklima":
//                System.out.println(name + ", is Jihad's mother!");
//                break;
//            case "Adiya":
//                System.out.println(name + ", is Jihad's elder sister!");
//                break;
//            case "Lamiya":
//                System.out.println(name + ", is Jihad's young sister!");
//                break;
//            case "Ahad":
//                System.out.println(name + ", is Jihad's elder brother!");
//                break;
//            case "Jihad":
//                System.out.println(name + ", is young child of his family!");
//                break;
//            default:
//                System.out.println(name + " is not Jihad's family member!");
//        }

        //Enhanced switch case. No, need any break;
        String var = "Chonchol";
        switch (var){
            case "Jihad" -> System.out.println(var + " is a software engineer");
            case "Polash" -> System.out.println(var + " is a web developer");
            case "Samiul" -> System.out.println(var + " is a civil engineer");
            case "Chonchol" -> {
                System.out.println(var + " is studying in B.Sc");
                System.out.println(var + " also a junior web developer!");
            }
            default -> System.out.println("Enjoy your life!");
        }
        System.out.println("Thanks for using my Java Code!");
    }
}
