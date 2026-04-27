public class VariableArguments {
//    static int sum(int a, int b){
//        int add = a+b;
//        return add;
//    }
//    static int sum(int a, int b, int c){
//        int add = a+b+c;
//        return add;
//    }

    //Variable Arguments
    static int sum(int ...arr){ //Don't need to method overloading
        // Available as int [] arr;
        int result = 0;
        for(int a: arr){
            result = result + a;
        }
        return result;
    }
    static int add(int x, int ...arr){ //Don't need to method overloading
        // Available as int [] arr;
        int result = x;
        for(int a: arr){
            result = result + a;
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println("Welcome to VarArgs Tutorial");
        System.out.println("The summation is nothing: " + sum() );
        System.out.println("The summation of 4 and 5 is " + sum(4,5) );
        System.out.println("The summation of 4,3 and 5 is " + sum(4,3, 5) );
        System.out.println("The summation of 4,3,6 and 5 is " + sum(4,3,6, 5) );
        System.out.println("The summation 5 is " + add(5) );
        System.out.println("The summation 5,8 and 9 is " + add(5,8,9) );
    }
}
