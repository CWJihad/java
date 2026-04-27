public class Practice {
    public static void main(String[] args) {
        int num = 14;
        boolean check = true;
        for (int i = 2; i < num; i++) {
            for (int j = 0; j < i%j; j++) {
                num = num % j;
                if (num == 0) {
                    check = false;
                    System.out.println("Given number is not prime");
                }
            }
        }
    }
}
