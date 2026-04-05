import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            Menu.show();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    String id = scanner.nextLine();

                    System.out.print("Enter Name: ");
                    String name = scanner.nextLine();

                    System.out.print("Enter Age: ");
                    int age = scanner.nextInt();

                    manager.addStudent(id, name, age);
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();
                    manager.removeStudent(id);
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    id = scanner.nextLine();

                    Student s = manager.findStudent(id);
                    if (s != null) {
                        s.display();
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    manager.displayAll();
                    break;

                case 0:
                    System.out.println("Exiting...");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}