class Box {

    int width;
    int height;

    Box() {   //no parameter set
        width = 5;
        height = 10;
    }

    void show() {
        System.out.println(width + " " + height);
    }
}
class constructordefault{
    public static void main(String args[]) {

        Box obj = new Box();
        obj.show();

    }
} 
