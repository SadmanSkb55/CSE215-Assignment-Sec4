package Q5;

public abstract class Animal implements SoundMaker {
    protected String name;

    public Animal(String name) {
        this.name = name;
    }

    public abstract void move();

    public void displayInfo() {
        System.out.println("Name: " + name);
    }
}
