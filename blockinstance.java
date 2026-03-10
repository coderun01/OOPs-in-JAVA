class Test {

    Test() {
        System.out.println("Constructor Executed");
    }
     // Instance Block
    {
        System.out.println("Instance Block Executed"); //always first
    }

}
class blockinstance{
    public static void main(String args[]) {

        Test t1 = new Test(); //Instance Block executes = Number of Objects Created
        Test t2 = new Test();

    }
}
//An Instance Initialization Block (Instance Block) is a block of code inside a class
//  that runs every time an object of the class is created, before the constructor