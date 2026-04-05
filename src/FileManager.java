import java.io.*;
import java.util.ArrayList;

public class FileManager {

    public static void saveToFile(ArrayList<Student> students) {
        try (PrintWriter writer = new PrintWriter("students.txt")) {
            for (Student s : students) {
                writer.println(s.getId() + "," + s.getName() + "," + s.getAge());
            }
        } catch (IOException e) {
            System.out.println("Error saving file.");
        }
    }

    public static ArrayList<Student> loadFromFile() {
        ArrayList<Student> students = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader("students.txt"))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");
                students.add(new Student(parts[0], parts[1], Integer.parseInt(parts[2])));
            }
        } catch (IOException e) {
            System.out.println("No previous data found.");
        }

        return students;
    }
}