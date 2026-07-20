import java.util.ArrayList;

public class StudentManager {

    private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    public void addStudent(String name, double marks) {
        students.add(new Student(name, marks));
    }

    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students available.\n");
            return;
        }

        System.out.println("\n-------------------------------");
        System.out.printf("%-20s %s\n", "Student", "Marks");
        System.out.println("-------------------------------");

        for (Student s : students) {
            System.out.println(s);
        }

        System.out.println("-------------------------------");
    }

    public double getAverageMarks() {

        if (students.isEmpty())
            return 0;

        double sum = 0;

        for (Student s : students) {
            sum += s.getMarks();
        }

        return sum / students.size();
    }

    public Student getHighestScorer() {

        if (students.isEmpty())
            return null;

        Student highest = students.get(0);

        for (Student s : students) {

            if (s.getMarks() > highest.getMarks()) {
                highest = s;
            }
        }

        return highest;
    }

    public Student getLowestScorer() {

        if (students.isEmpty())
            return null;

        Student lowest = students.get(0);

        for (Student s : students) {

            if (s.getMarks() < lowest.getMarks()) {
                lowest = s;
            }
        }

        return lowest;
    }

    public void displaySummary() {

        if (students.isEmpty()) {
            System.out.println("\nNo student records available.\n");
            return;
        }

        Student highest = getHighestScorer();
        Student lowest = getLowestScorer();

        System.out.println("\n========== SUMMARY REPORT ==========");
        System.out.println("Total Students : " + students.size());
        System.out.printf("Average Marks  : %.2f\n", getAverageMarks());
        System.out.println("Highest Marks  : " + highest.getName() + " (" + highest.getMarks() + ")");
        System.out.println("Lowest Marks   : " + lowest.getName() + " (" + lowest.getMarks() + ")");
        System.out.println("====================================");
    }
}