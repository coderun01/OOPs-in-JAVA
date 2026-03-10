class Student {   //Isme ek object ki values dusre object mein copy hoti hain.

    int id;

    Student(int i) {
        id = i;
    }

    Student(Student s) {
        id = s.id;
    }

    void show() {
        System.out.println(id);
    }
}
class constructorcopy{
    public static void main(String args[]) {

        Student s1 = new Student(10);
        Student s2 = new Student(s1);

        s1.show();
        s2.show();

    }
}
