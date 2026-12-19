package Q2;

public class SchoolManager {
    private Student[] studentArray;
    private int count;

    public SchoolManager() {
        studentArray = new Student[5];
        count = 0;
    }

    public void registerStudent(Student s) {
        if (count >= studentArray.length) {
            System.out.println("Array is full. Cannot register " + s.name);
            return;
        }
        studentArray[count] = s;
        count++;
    }

    public void getAttendance(String name) {
        for (int i = 0; i < count; i++) {
            if (studentArray[i].name.equals(name)) {
                System.out.println(name + " attendance: " + studentArray[i].attendance);
                if (studentArray[i].attendance < 40) {
                    System.out.println("low attendance");
                }
                return;
            }
        }
        System.out.println(name + " not found.");
    }

    public void display(String name) {
        for (int i = 0; i < count; i++) {
            if (studentArray[i].name.equals(name)) {
                printStudent(studentArray[i]);
                return;
            }
        }
        System.out.println(name + " not found.");
    }

    public void display() {
        for (int i = 0; i < count; i++) {
            printStudent(studentArray[i]);
        }
    }

    private void printStudent(Student s) {
        System.out.println(s.name + " | " + s.house + " | Year " + s.currentYear + " | Attendance: " + s.attendance);
    }
}
