package Abstraction;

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

    abstract class Birds {  //can have abstract and concrete method
        abstract void say();

        abstract void fly();
    }

    class Crow extends Birds {
        void say() {
            System.out.println("Crow Says");
        }

        void fly() {
            System.out.println("Crow Fly");
        }
    }

        class Parrot extends Birds {
            void say() {
                System.out.println("Parrot Says");
            }

            void fly() {
                System.out.println("Parrot Fly");
            }
        }

