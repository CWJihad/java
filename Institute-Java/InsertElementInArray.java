import java.util.Scanner;

public class InsertElementInArray {
    public static void main(String[] args) {
        int SIZE = 10; // maximum size of the array
        int[] arr = {1, 2, 3, 4, 5, 0, 0, 0, 0, 0}; // initial elements
        int n = 5; // current number of elements in the array
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the position to insert (1 to " + (n + 1) + "): ");
        int position = sc.nextInt(); //5
        System.out.print("Enter the element to insert: ");
        int element = sc.nextInt(); //60

        // Check if the position is within the array range
        if (position < 1 || position > n + 1) { //position = 5;
            System.out.println("Invalid position!");
        } else {
            // Shift elements to the right
            for (int i = n; i >= position - 1; i--) { // position = 5; n = 5; i = n means i = 5; i >= 5-1 --> i >= 4;
                arr[5 + 1] = arr[5];
            }

            // Insert the new element
            arr[position - 1] = element;
            n++; // Increase the count of elements

            // Display the updated array
            System.out.print("Array after insertion: ");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ");
            }
            System.out.println();
        }
        
        sc.close();
    }
}

