import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {

            System.out.println("\n==================================");
            System.out.println("     STUDENT GRADE TRACKER");
            System.out.println("==================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Display Summary");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");

            int choice;

            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Invalid input!");
                continue;
            }

            switch (choice) {

                case 1:

                    System.out.print("Enter Student Name: ");
                    String name = sc.nextLine();

                    double marks;

                    while (true) {

                        try {

                            System.out.print("Enter Marks (0-100): ");
                            marks = Double.parseDouble(sc.nextLine());

                            if (marks < 0 || marks > 100) {
                                System.out.println("Marks should be between 0 and 100.");
                                continue;
                            }

                            break;

                        } catch (Exception e) {
                            System.out.println("Invalid marks!");
                        }
                    }

                    manager.addStudent(name, marks);
                    System.out.println("Student added successfully.");
                    break;

                case 2:
                    manager.displayStudents();
                    break;

                case 3:
                    manager.displaySummary();
                    break;

                case 4:
                    System.out.println("Thank you for using Student Grade Tracker.");
                    sc.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}