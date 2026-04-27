public class MultidimensionalArray {
    public static void main(String[] args) {
        int [] marks; // a 1-D array
        int [] [] flats; // a 2-D array
        flats = new int [2][3];
        //First row with First colum
        flats [0][0] = 101;
        flats [0][1] = 102;
        flats [0][2] = 103;
        //Second row with second colum
        flats [1][0] = 201;
        flats [1][1] = 202;
        flats [1][2] = 203;
        // System.out.println(flats.length);

        // Displaying the 2-D array (for loop)
        System.out.println("Printing a 2-D array using for loop");
        System.out.println("First Floor");
        for (int i = 0; i < flats.length; i++) {
            // System.out.print(flats[i]);
            for (int j = 0; j <= flats.length; j++) {
                System.out.print(flats[i][j] + " ");
            }
            System.out.println();
            if (i == 0){
                System.out.println("Second Floor");
            }
        }
        // Similarly a 3-D array can be created as follows:
        String [][][] arr = new String [2][3][4]; // rows, columns, per piece value have 4 size array

    }
}
