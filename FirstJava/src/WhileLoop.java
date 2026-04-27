public class WhileLoop {
    public static void main(String[] args) {
        System.out.println(1);
        System.out.println(2);
        System.out.println(3); // ----------n --> it is manually and hard coded

        //This is automatically and smart way to repeating one task again and again
        System.out.println("While Loop");
        int i = 1;
        while (i <= 3){
            System.out.println(i);
//            i = i + 1; or
            i++;
        }

        // Quick Quiz Print 100 to 200
        i = 100;
        while (i <= 200){
            System.out.println(i);
            i = i +1;
        }

    }
}
