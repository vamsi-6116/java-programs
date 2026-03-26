class ThisAsReturn {
    int a, b;
    ThisAsReturn() {
        a = 10;
        b = 20;
    }
    ThisAsReturn get() {
        return this;   
    }
    void display() {
        System.out.println("a = " + a);
        System.out.println("b = " + b);
    }
    public static void main(String[] args) {
        ThisAsReturn obj = new ThisAsReturn();
        obj.get().display();      }
}