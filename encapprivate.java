class Student {

    // private variable
    private int age;

    // setter method
    public void setAge(int age) {
        this.age = age;
    }

    // getter method
    public int getAge() {
        return age;
    }
}

public class encapprivate {
    public static void main(String args[]) {

        Student s = new Student();

        s.setAge(20);              // setting value
        System.out.println(s.getAge());  // getting value
    }
}