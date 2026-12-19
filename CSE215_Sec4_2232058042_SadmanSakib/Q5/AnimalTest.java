package Q5;

public class AnimalTest {
    public static void main(String[] args) {
        Animal a = new Dog("Spyke");
        a.makeSound();
        a.move();
        a.displayInfo();

        System.out.println();

        Dog d = (Dog) a;
        d.makeSound();
        d.move();
        d.displayInfo();

        System.out.println();

        Animal animalRef = new Dog("Spyke");
        try {
            Cat c = (Cat) animalRef;
            c.makeSound();
        } catch (ClassCastException e) {
            System.out.println("Caught ClassCastException: cannot cast Dog to Cat.");
        }
    }
}
