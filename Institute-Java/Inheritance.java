class Student{
    String name;
    int roll;
    String semester;
    float marks;
}
class Jihad extends Student{ //Inheritance class
    void getData(){
        name = "Jihad";
        roll = 726529;
        semester = "5th";
        marks = 95.5f;
    }
    void display(){
        getData();
        System.out.println("Student name is " + name + 
        ".\nHe is studying on " + semester + " semester." + 
        "\nHis roll is " + roll + " and marks is " + marks);
    }
}
public class Inheritance {
    public static void main(String[] args) {  
        Jihad s1 = new Jihad();
        s1.display();
        
    }
}
