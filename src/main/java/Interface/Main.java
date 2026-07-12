package Interface;

public class Main {
    public static void main(String[] args) {
        Dobird(new Crow());
        Dobird(new Parrot());
    }

    public static void Dobird(Birds s) {
        s.say();
        s.fly();
    }

}

interface Birds {
    void say(); //no need to write abstract keyword or any keyword, its public,static,final by default
    void fly();
}

class Crow implements Birds {
    public void say() {    //as interface is publicly used and by default method in interface is public, need to declare method as public
        System.out.println("Crow Says");
    }

    public void fly() {
        System.out.println("Crow Fly");
    }
}

class Parrot implements Birds {
    public void say() {
        System.out.println("Parrot Says");
    }

    public void fly() {
        System.out.println("Parrot Fly");
    }
}