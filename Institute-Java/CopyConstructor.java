class Student {
    int Roll;
    Student(int R){
        Roll = R;
    }
    Student(Student s){ //CopyConstructor
        Roll = s.Roll;
    }
    void display(){
        System.out.println("Roll is: " + Roll);
    }
    
}
public class CopyConstructor {
    public static void main(String[] args) {
        Student s1 = new Student(101);
        s1.display();
        Student s2 = new Student(s1);
        s2.display();
        System.out.println("Both are same");
    }
    
}
