import java.util.Scanner;
public class ArrayPractice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //Pov 1: create floats array and calculate their sum
//        float [] points = {2.5f,3.5f,5.5f,8.5f,10.5f};
//        float sum = 0;
//        for (int i = 0; i < points.length; i++) {
//            sum += points[i];
//        }
//        System.out.println("Summation of 5 float numbers are: " + sum);

        // Pov 2: find a user given element which is available in array or not
//        System.out.print("Enter your value to find: ");
//        int userValue =sc.nextInt();
//        int [] values = {1,2,3,4,5,6,7,8,9,0};
//        boolean find = false;
//        for (int i = 0; i < values.length; i++) {
//            if (userValue == values[i]) {
//                find = true;
//                break; // when match element. we don't need to check. so, i break the loop for saving my time
//            }
//        }
//        if (find){
//            System.out.println("Your value is: " + userValue + " and it is available in the array");
//        }
//        else {
//            System.out.println("Your value is: " + userValue + " and it is not available in the array");
//        }

        // Pov 3: calculate the average  marks from an array containing marks of all students in physics
//        System.out.print("How many student attend the physics class test: ");
//        int students = sc.nextInt();
//        System.out.println("Enter all students physics marks: ");
//        int [] marks = {};
//        float summation = 0;
//        for (int i = 0; i < students; i++) {
//            marks[i] = sc.nextInt();
//        }
//        for (int j = 0; j < students; j++) {
//            summation = summation + marks[j];
//        }
//        float average = summation/students;
//        System.out.println("The average is: " + average);

        // Pov 3: calculate the average  marks from an array containing marks of all students in physics using for-each loop
//        float [] marks = {2.5f,3.5f,5.5f,8.5f,10.5f};
//        float sum = 0;
//        for (float mark : marks) {
//            sum += mark;
//        }
//        float average = sum/marks.length;
//        System.out.println("Average of all students physics marks is: " + average);

        // Pov 5: reverse an array //Vary important this question
//        int [] arr = {1,2,3,4,5,2,3,4,53,42,34};
//        int len = arr.length;
//        int n = len/2; // n is the highest integer number of the array
//        // OR
////        n = Math.floorDiv(len, 2);
//        int temp;
//        System.out.print("Before reverse the array: ");
//        for (int value : arr){
//            System.out.print(value + " ");
//        }
//        for (int i = 0; i < n; i++) {
//            // Swap = arr[i] and arr[len-1-i] to each other
//            temp = arr[i]; //temp = arr[i] = 1
//            arr[i] = arr[len-1-i]; // arr[i] = arr[len-1-i] = 3
//            arr[len-1-i] = temp; // arr[len-1-i] = temp;
//        }
//        System.out.print("\nAfter reverse the array:  ");
//        for (int element : arr) {
//            System.out.print(element + " ");
//        }

        //Pov 6: find the maximum element in the array
//        int [] mini = {1,2,3,4,5,2,3,4,53,42,34};
//        int temp = mini[0];
//        for (int i = 1; i < mini.length; i++) {
//            if (temp < mini[i]){
//                temp = mini[i];
//            }
//        }
//        System.out.println("The maximum number of the array is: " + temp);

        //Pov 7: find the minimum element in the array
//        int [] mini = {10,20,38,46,57,2,43,34,53,42,34};
//        int temp = mini[0];
//        for (int i = 1; i < mini.length; i++) {
//            if (temp > mini[i]){
//                temp = mini[i];
//            }
//        }
//        System.out.println("The minimum number of the array is: " + temp);

        //Pov 8: check the array is sorted or not
//        int [] arr = {10,20,38,46,57,2,43,34,53,42,34}; // Is not sorted
        int [] arr = {9,10,13,15,17,20,27,30,38,40,50}; // Is sorted
        boolean isSorted = true;
        for (int i = 0; i < arr.length-1; i++) {
            if (arr[i] > arr[i+1]) {
                isSorted = false;
                break;
            }
        }
        if (isSorted){
            System.out.println("Array is sorted");
        }
        else {
            System.out.println("Array is not sorted");
        }

    }
}
