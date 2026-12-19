package Q2;

public class HogwartsTest {
    public static void main(String[] args) {
        SchoolManager manager = new SchoolManager();

        Student s1 = new Student("Harry Potter", "Gryffindor", 7, 35);
        Student s2 = new Student("Hermione Granger", "Gryffindor", 7, 65);
        Student s3 = new Student("Draco Malfoy", "Slytherin", 6, 90);
        Student s4 = new Student("Luna Lovegood", "Ravenclaw", 4, 40);
        Student s5 = new Student("Cedric Diggory", "Hufflepuff", 6, 5);
        Student s6 = new Student("Tom Riddle", "Slytherin", 7, 100);

        manager.registerStudent(s1);
        manager.registerStudent(s2);
        manager.registerStudent(s3);
        manager.registerStudent(s4);
        manager.registerStudent(s5);
        manager.registerStudent(s6); 

        System.out.println();
        manager.getAttendance("Harry Potter");
        manager.getAttendance("Draco Malfoy");
        manager.getAttendance("Luna Lovegood");

        System.out.println();
        manager.display("Cedric Diggory");

        System.out.println();
        manager.display();
    }
}
