class Animal {

    protected void sound() {
        System.out.println("Animal makes sound");
    }
}

class Dog extends Animal {
}
class encapprotected{
    public static void main(String args[]) {

        Dog d = new Dog();
        d.sound();   // accessing protected method

    }
}