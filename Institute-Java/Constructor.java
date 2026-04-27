class Student {
    int roll;
    String name;
    float mark;
    public Student(){ //Constructor Method
        name = "Jihad";
        roll = 19;
        mark = 97.5f;
        System.out.println("Name: " + name);
        System.out.println("Roll: " + roll);
        System.out.println("Marks: " + mark);
        System.out.println("The summation of roll and marks is: " + (roll + mark));
    }
}
public class Constructor {
    public static void main(String[] args) {
        Student s = new Student(); //No need to call constructor cause it automatically called by compiler when Class Object create

    }
}
