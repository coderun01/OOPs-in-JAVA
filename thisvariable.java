class Student {   //this keyword is used to refer to the current object of the class.

    int id;

    Student(int id) {
        this.id = id;   // this.id = instance variable
    }

    void display() {
        System.out.println(id);
    }
}
class thisvariable{
    public static void main(String args[]) {
        Student s = new Student(10);
        s.display();
    }
}
