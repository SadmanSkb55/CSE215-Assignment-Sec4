package Q5;

public class Dog extends Animal {

    public Dog(String name) {
        super(name);
    }

    public void makeSound() {
        System.out.println(name + " says: Woof!");
    }

    public void move() {
        System.out.println(name + " runs around.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Animal Type: Dog");
    }
}
