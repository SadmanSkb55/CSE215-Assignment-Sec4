package Q6;

public class Voter {
    private String name;
    private int age;

    public Voter(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void checkEligibility() throws UnderAgeException {
        if (age < 18) {
            throw new UnderAgeException("Age must be at least 18.");
        }
    }
}