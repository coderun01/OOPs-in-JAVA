abstract class Animal {

    abstract void sound();   // abstract method
    abstract void eat();   // abstract method
}

class Dog extends Animal {

    void sound() {
        System.out.println("Dog barks");
    }
    void eat(){
        System.out.println("meat");
    }
}

class Cow extends Animal {

    void sound() {
        System.out.println("Cow moos");
    }
    void eat(){
        System.out.println("grass");
    }
}
class abstractionabstract{
    public static void main(String args[]) {

        Dog d = new Dog();
        Cow c = new Cow();

        d.sound();
        d.eat();
        c.sound();
        c.eat();

    }
}
