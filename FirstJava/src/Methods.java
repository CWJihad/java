public class Methods {
    //Static method call direct in main function without object
    static int YesStatic(int x, int y){ // (Parameters)
        int z;
        if(x>y){
            z = x+y;
        }
        else{
            z = (x+y)*5;
        }
        return z;
    }
    //Without static key word we should use object to call the method
    int NonStatic(int x, int y){ // (Parameters)
        int z;
        if(x>y){
            z = x+y;
        }
        else{
            z = (x+y)*5;
        }
        return z;
    }

    public static void main(String[] args) {
        Methods obj = new Methods(); //I made class object
        //Static method call
        int num1 = 10;
        int num2 = 20;
        // arguments declaration
        int sum = YesStatic(num1,num2);
        //access or call method
        System.out.println("This is a static method " + sum);

        //NonStatic method call
        num1 = 20; //variable reassign
        num2 = 10;
        sum = obj.NonStatic(num1, num2); //Method invocation using object creation
        System.out.println("This is a non static method " + sum);

    }
}
