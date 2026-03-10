class Test {

    // Static Block
    static {    //can execute without object
        System.out.println("Static Block Executed"); //execute only once  and at first
    }

    Test() {
        System.out.println("Constructor Executed");
    }
}
class blockstatic{
    public static void main(String args[]) {

        Test t1 = new Test();
        Test t2 = new Test();

    }
}
//execution order
//1. Static Block
//2. Instance Block
//3. Constructor