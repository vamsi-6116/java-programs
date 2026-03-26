class ThisExample {
    int a, b;
    ThisExample(int a, int b) {
        System.out.println("a is " + a + " b is " + b);
    }

    public static void main(String args[]) {
        ThisExample te = new ThisExample(10, 20);
    }
}