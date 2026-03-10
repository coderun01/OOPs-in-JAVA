class Animal {
    String color = "White";
}

class Dog extends Animal {
    String color = "Black";

    void showColor() {
        System.out.println(super.color); // parent class variable
        System.out.println(color);       // child class variable
    }
}
class supervariable{
    public static void main(String args[]) {
        Dog d = new Dog();
        d.showColor();
    }
}