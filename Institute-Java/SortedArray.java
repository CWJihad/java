import java.util.Arrays;
public class SortedArray {
    public static void main(String[] args) {
        int num [] = {2,5,4,1,6,11,9,8,10,20};
        System.out.print("Before ascending: ");
        for (int value : num) {
            System.out.print(value + " ");
        }
        System.out.println();
        Arrays.sort(num);
        System.out.print("After ascending: ");
        for (int element : num) {
            System.out.print(element + " ");
        }
        
        
    }
}
