class Animal {
    Animal(int q) {
        System.out.println("Animal Constructor");
    }
}

class Dog extends Animal {
    Dog(int p) {
        super(20); // calls parent constructor or super cons..
        System.out.println("Dog Constructor");
    }
}
class superconstructor{
    public static void main(String args[]) {
        Dog d = new Dog(10);   //subclass cons.. called
    }
}
//this  → current class object
//super → parent class object