public class IncrementAndDecrement {
    public static void main(String[] args) {
//        int a = 5;
//        System.out.println(a++); // output 5 but after that output will be 6
//        System.out.println(a); // cause operand after ++ means 5 first then increment those value by 1
//
//        int b = 5;
//        System.out.println(++b); // output 6 but after that output will be normal no change.
//        System.out.println(b); // cause operand before ++ means at first increment the value by 1 then execute
//
//        int j = 10;
//        System.out.println(--j);
//        System.out.println(j);
//
//        int k = 10;
//        System.out.println(k--);
//        System.out.println(k);

//        Quick Quiz: What will be the value of the following expression (x)
//        int y = 7;
//        int x = ++y + 8;
//        System.out.println(x);

        char ch = 'J';
        System.out.print(ch+""+--ch+""+--ch);
        --ch;
        --ch;
        --ch;
        --ch;
        --ch;
        --ch;
        System.out.print(--ch);
        ++ch;
        ++ch;
        System.out.println(++ch);

    }
}
