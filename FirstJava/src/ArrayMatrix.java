public class ArrayMatrix {
    public static void main(String[] args) {
        // Pov 4: Summation of two matrix of size 2X3
        //in the below is hard for 2D declaration
//        int [][] matrix = new int [2][3];
//        matrix [0][0]=3;
//        matrix [0][1]=4;
//        matrix [0][2]=5;
//
//        matrix [1][0]=1;
//        matrix [1][1]=2;
//        matrix [1][2]=3;

        // but another way we have that is easy like in the below
        int [][] matrix1 = {{1,4,3}, // row 1 = value or colum 3
                {8,2,6}}; // row 2 = value or colum 3

        int [][] matrix2 = {{3,2,7}, // row 1 = value or colum 3
                {1,4,2}}; // row 2 = value or colum 3\

        int [][] result = {{0,0,0}, // row 1 = value or colum 3

                {0,0,0}}; // row 2 = value or colum 3

        //Normal no understanding shortly solve
        for (int i = 0; i < matrix1.length; i++) {
            for (int j = 0; j <= matrix2.length; j++) {
                result[i][j] = matrix1[i][j] * matrix2[i][j];
                System.out.print(result[i][j] + " ");
            }
            System.out.println();
        }

        //Details with understanding but high time need to solve and hard to code
//        System.out.println("Matrix sum process");
//        for (int i = 0; i < matrix1.length; i++) {
//            for (int j = 0; j <= matrix1.length; j++) {
//                System.out.print(matrix1[i][j] + " ");
//            }
//            System.out.print("\t+ \t");
//            for (int j = 0; j <= matrix1.length; j++) {
//                System.out.print(matrix2[i][j] + " ");
//            }
//            System.out.println();
//
//        }
//        //Result
//        System.out.println("__________________");
//        for (int i = 0; i < matrix1.length; i++) {
//            for (int j = 0; j <= matrix1.length; j++) {
//                result[i][j] = matrix1[i][j] + matrix2[i][j];
//                if (i==0 || i==1){
//                    System.out.print("\t");
//                }
//                System.out.print(result[i][j] + " ");
//            }
//            System.out.println();
//        }
//        System.out.println("Two Matrix Sum");
    }
}
