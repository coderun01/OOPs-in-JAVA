class Demo {

    Demo() {
        this(10);   // calling parameterized constructor
        System.out.println("Default Constructor");
    }

    Demo(int x) {
        System.out.println("Parameterized Constructor: " + x);
    }
}
class thisconstructor{
    public static void main(String args[]) {
        Demo d = new Demo();
    }
}
//this  → current class object
//super → parent class object