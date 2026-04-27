public class BreakContinue {
    public static void main(String[] args) {
        // Break and Continue using loops!

        //How to work break?
//        for(int i=1; i<5;i++){
//            System.out.print(i);
//            System.out.println(". Java is great");
//            if (i==2){
//                System.out.println("Ending the loop!");
//                break; //Break = to get out of the loop. Is loop condition true of false break don't care it
//            }
//        }

//        int i = 1;
//        while (i < 5){
//            System.out.println(i +". Java is great");
//            if (i == 2){
//                System.out.println("Ending the loop!");
//                break;
//            }
//            i++;
//        }
//        do {
//            System.out.println(i +". Java is great!");
//            if (i == 2){
//                System.out.println("Ending the loop!");
//                break;
//            }
//            i++;
//        }
//        while (i < 5);
//        System.out.println("Loop ends here!");

        //How to work Continue?
//        for(int i=1; i<=20;i++){
//            if (i==2 || i==3 || i >= 15){
//                System.out.println("Iteration: "+i+" --> Ignore and next iteration!");
//                continue; // Continue = execute code and ignore current iteration. Then continue the next iteration
//            }
//            //Example: Continue is execute their given statement when i==2
//            // and ignore 'continue' after code and continue to the next iteration
//            System.out.print(i);
//            System.out.println(". Java is great");
//        }

        int i = 0;
//        while (i < 5){
//            i++;
//            if (i == 2){
//                System.out.println("Iteration: "+i+" --> Ignore and next iteration!");
//                continue;
//            }
//            System.out.println(i +". Java is great");
//        }

        do {
            i++;
            if (i == 2){
                System.out.println("Iteration: "+i+" --> Ignore and next iteration!");
                continue;
            }
            System.out.println(i +". Java is great");
        }while (i < 5);
        System.out.println("Loops ends here!");

    }
}
