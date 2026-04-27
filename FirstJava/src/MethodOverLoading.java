public class MethodOverLoading {
    static void tellJoke(){ // if you don't need to return anything use void
        System.out.print("I invent new word\nPhysco");
    }
    static void change(int a){ // a = copies of value x
        a =87;
    }
    static void change2(int [] arr){ // a = copies of value x
       arr[0]=70;
    }

    //Method Over Loading examples
    static void person(int age,String name){
        System.out.println("My name is " + name +" and age is "+age);
    }
    static void person(String name){
        System.out.println("Just name " + name);
    }
    static void person(int age){
        System.out.println("Just age " + age);
    }
    public static void main(String[] args) {
//        tellJoke();
//        int x = 50;
//        change(x);
//        System.out.println("The value of x after running cahge is: " +x);

//        int [] marks = {23,53,54,87,24,86};
//        change2(marks);
//        System.out.println("After call change2 method for array reference: " + marks[0]);

        // Method OverLoading = many method have same name , same return type but theirs parameters will be different type

        person(16);
        person(16,"Jihad");
        person("Ahad");
    }
}
