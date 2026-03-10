class Demo {

    int x = 5;   // default variable

    void show() {
        System.out.println("Value: " + x);
    }
}
class encapdefault{
    public static void main(String args[]) {

        Demo d = new Demo();
        d.show();

    }
}
