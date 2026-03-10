class Box {

    int width;
    int height;

    Box(int w, int h) {
        width = w;
        height = h;
    }

    void show() {
        System.out.println(width + " " + height);
    }
}
class constructorparameterised{
    public static void main(String args[]) {

        Box obj1 = new Box(5,10);
        Box obj2 = new Box(20,30);

        obj1.show();
        obj2.show();

    }
}