public class IntroArray {
    public static void main(String[] args) {
        /* class of 5000 students -> you have to store marks of these 500 students
        you have 2 options
            1. create 500 variables
            2. use arrays (recommended)
            note:
            array_size or array_length = n and
            array execute with index number. It's start form 0 to n-1
            */



        /* 1st. way array declaration
        int [] marks = new int[5]; // Declaration + Memory Allocation! --> single line declaration
        // Initialization
        marks[0] = 59;
        marks[1] = 34;
        marks[2] = 32;
        marks[3] = 76;
        marks[4] = 54;
        // marks[5] = 54; Throws an error
        System.out.println(marks[4]);
         */

        /* 2no. way array declaration
        int [] marks; // Declaration and
        marks = new int[5]; // Then Memory Allocation
        //Initialization
        marks[0] = 59;
        marks[1] = 34;
        marks[2] = 32;
        marks[3] = 76;
        marks[4] = 54;
        // marks[5] = 54; Throws an error
        System.out.println(marks[4]);
         */

//        3rd. way array declaration
        int [] marks = {34, 36, 67, 12, 75, 86}; // Declaration, memory allocation and initialization in single line
        System.out.println(marks[3]);
    }
}
