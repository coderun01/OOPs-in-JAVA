class Test {

    void show() {
        System.out.println("Hello");
    }

    void display() {
        this.show();   // calling method using this
    }
}
class thismethod{
    public static void main(String args[]) {
        Test t = new Test();
        t.display();
    }
}
