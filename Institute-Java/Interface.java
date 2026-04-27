interface Student {
    static final String name = "Md Jihad Khan";
    static final int roll = 726529;
}

class Jihad implements Student{
    public float marks;
    void getData(){
        marks = 90.5f; 
    }
    void display(){
        getData();
        System.out.println("The student name is " + name + 
        ".\nHis roll is " + roll + "and marks is " + marks);
    }
}


public class Interface {
    public static void main(String[] args) {
        Jihad s1 = new Jihad();
        s1.display();
    }
}