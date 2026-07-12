package polymorphism;

public class Main {
    public static void main(String[] args) {
        //Shape c = new Circle();
        doDraw(new Circle());
    }
    public static void doDraw(Shape s){
        s.draw();
    }
}
