class ClassVariable {
    
    int sum;//Instance variable
    public void Instance(int a, int b){
        sum = a+b;
        System.out.println("This is an instance variable: " + sum);
    }

    static float average; //static variable
    public void Static(int a, int b){
        average = (a+b)/2f;
        System.out.println("This is a static variable: " + average);
    }

    public int Local(){
        int num = 100; //Local variable
        // System.out.println("This is a local variable " + (num - 50));
        return num - 50;
    }
    public static void main(String[] args) {
        ClassVariable variable;
        variable = new ClassVariable();
        variable.Instance(10,20);
        variable.Static(10,20);
        System.out.println("This is a local variable: " + variable.Local());
    }
}
