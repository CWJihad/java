public class ConditionalLogical_If_Else1 {
    public static void main(String[] args) {

        int age = 26;
        if (age > 17){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }

        age = 26;
        if (age < 17){
            System.out.println("True");
        }
        else{
            System.out.println("False");
        }

        int num = 18;
        if ( num == 18){
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }

        if ( num != 18){
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }

        int number = 20;
        boolean chcek = (number>=18);
        if ( chcek){
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }

        chcek = (number<=18);
        if ( chcek){
            System.out.println("True");
        }
        else {
            System.out.println("False");
        }

    }
}
