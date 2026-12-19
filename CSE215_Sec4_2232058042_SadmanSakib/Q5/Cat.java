package Q5;

public class Cat extends Animal {

    public Cat(String name) {
        super(name);
    }

    public void makeSound() {
        System.out.println(name + " says: Meow!");
    }

    public void move() {
        System.out.println(name + " sneaks around quietly.");
    }
}
