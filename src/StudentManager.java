import java.util.ArrayList;

public class StudentManager {
    private ArrayList<Student> students;

    public StudentManager() {
        students = FileManager.loadFromFile();
    }

    public void addStudent(String id, String name, int age) {
        if (!Validator.isValidId(id) || !Validator.isValidName(name) || !Validator.isValidAge(age)) {
            System.out.println("Invalid input.");
            return;
        }

        students.add(new Student(id, name, age));
        FileManager.saveToFile(students);
        System.out.println("Student added!");
    }

    public void removeStudent(String id) {
        Student s = findStudent(id);
        if (s != null) {
            students.remove(s);
            FileManager.saveToFile(students);
            System.out.println("Student removed!");
        } else {
            System.out.println("Student not found.");
        }
    }

    public Student findStudent(String id) {
        for (Student s : students) {
            if (s.getId().equals(id)) {
                return s;
            }
        }
        return null;
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students available.");
        } else {
            for (Student s : students) {
                s.display();
            }
        }
    }
}