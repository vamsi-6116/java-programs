class StaticVariable {
    int rollno;
    String name;
    static String clgname = "AUS"; 
    public StaticVariable(int r, String n) {
        rollno = r;
        name = n;
    }

    void Display() {
        System.out.println("Roll No: " + rollno + ", Name: " + name + ", College: " + clgname); 
    }

    public static void main(String[] args) { 
        StaticVariable s1 = new StaticVariable(101, "Vinay");
        StaticVariable s2 = new StaticVariable(102, "Bha");
        s1.Display();
        s2.Display();
    }
}