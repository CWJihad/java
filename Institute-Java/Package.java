class Details {
    String name;
    int roll;
    float marks;
    String instituteName;
    public void GetData(){
        name = "Jihad";
        instituteName = "Pabna Polytechnic Institute";
        roll = 726529;
        marks = 96.5f;
    }
    public void show(){
        System.out.println("My name is " + name + " and roll is " + roll + ".\nI am studied in " + instituteName + "\nI got marks in Java is " + marks);
    }
    
}

public class Package {
    public static void main(String[] args) {
        Details p = new Details();
        p.GetData();
        p.show();
    }
}
