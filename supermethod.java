
class Animal {
    void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
    void sound() {
        System.out.println("Dog barks");
    }

    void display() {
        super.sound();  // calling parent method
        sound();        // child method
    }
}
class supermethod{
    public static void main(String args[]) {
        Dog d = new Dog();
        d.display();
    }
}