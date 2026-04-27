import java.util.Arrays;
public class Ascending {
    public static void main(String[] args) {
        int arr[] ={12,242,54,1,75,23,75,24,70,0};
        System.out.print("Before ascending: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }
        System.out.println();
        Arrays.sort(arr);
        System.out.print("After ascending: ");
        for (int i : arr) {
            System.out.print(i + " ");
        }
    }
}
