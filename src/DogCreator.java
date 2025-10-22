package src;

public class DogCreator {
    public static void main(String[] args) {
        Dog barsik = new Dog();
        Dog bobik = new Dog();
        Dog vov = new Dog();

        barsik.name = "barsic";
        bobik.name = "bobik";

        barsik.bark();
        bobik.bark();
        vov.bark();

    }
}
