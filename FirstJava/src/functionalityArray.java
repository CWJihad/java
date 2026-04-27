public class functionalityArray {
    public static void main(String[] args) {

        /*
        int [] num = {54, 58, 34, 75, 23, 63};
        System.out.println("This integer array size is: " + num.length);
        System.out.println("The array last index = len-1 = " + num.length +" - 1 = " + (num.length - 1));
        System.out.println("This is array last index value: "+num[num.length - 1]); // len = 6 and len - 1 = 5 index = 63
        System.out.println("Array last index value: " +num[5]);
         */

        /*
        float [] point = {54.5f, 58.5f, 34.5f, 75.5f};
        System.out.println("This floating point array size is: " + point.length);
        System.out.println("Index = 3 "+ "Value = " +point[3] );
        */

        /*
        String [] students = {"Jihad", "Polash", "Samiul", "Conchol", "Hasan", "Hira", "Harray"};
        System.out.println("This String array size is: " + students.length);
        System.out.println("This array last index is: " + (students.length - 1) +" --> value: "+ students[students.length-1]);
        System.out.println("Index = 0 "+ "--> Value = " + students[0] );
         */

//        int [] num = {54, 58, 34, 75, 23, 63};

        //Simple but not smart way to display
//        System.out.println(num[0]);
//        System.out.println(num[1]);
//        System.out.println(num[2]);
//        System.out.println(num[3]);
//        System.out.println(num[4]);

        //Easy and smart way to display
//        System.out.println("Array traversing with forward order");
//        for (int i = 0; i < num.length ; i++) {
//            System.out.println(num[i]);
//        }
//
//        //Quick quiz: array traverse with reverse order
//        System.out.println("\nArray traversing with reverse order");
//        for (int i = num.length - 1; i >= 0; i--) {
//            System.out.println(num[i]);
//        }

        //Enhanced loop = display all elements in the array
        int [] numbers = {54, 58, 34, 75, 23, 63};
        for (int number : numbers) {
            System.out.println(number);
        }

        String [] names = {"\nJihad", "Polash", "Samiul", "Conchol", "Hasan", "Hira", "Harray"};
        for (String name : names) {
            System.out.println(name);
        }
    }
}
