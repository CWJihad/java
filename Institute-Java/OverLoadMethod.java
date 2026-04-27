public class OverLoadMethod {
    void person(String name, int age){
        System.out.println("Name: " + name +"\nAge: "+ age);
    }
    void person(String name){
        System.out.println("Name: " + name);
    }
    void person(String name, int age, float marks){
        System.out.println("Name: " + name +"\nAge: "+ age +"\nMarks: " + marks);
    }
    public static void main(String[] args) {
        OverLoadMethod m = new OverLoadMethod();
        m.person("Jihad");
        System.out.println();
        m.person("Jihad",20,95.5f);
        System.out.println();
        m.person("Jihad",19);
    }
}
