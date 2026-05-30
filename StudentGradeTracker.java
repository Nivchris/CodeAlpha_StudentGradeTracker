import java.util.Scanner;

public class StudentGradeTracker {

    static Scanner sc = new Scanner(System.in);

    static String[] names;
    static double[] marks;
    static int count = 0;

    public static void main(String[] args) {

        System.out.print("Enter number of students: ");
        int size = sc.nextInt();

        names = new String[size];
        marks = new double[size];

        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Add Students");
            System.out.println("2. View Report");
            System.out.println("3. Search Student");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                addStudents();
            }
            else if (choice == 2) {
                viewReport();
            }
            else if (choice == 3) {
                searchStudent();
            }
            else if (choice == 4) {
                System.out.println("Exiting... Bye!");
            }
            else {
                System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 4);

        sc.close();
    }

    // Add students
    public static void addStudents() {

        System.out.println("\n--- ADD STUDENTS ---");

        while (count < names.length) {

            System.out.print("Enter name: ");
            names[count] = sc.next();

            System.out.print("Enter marks: ");
            marks[count] = sc.nextDouble();

            count++;

            if (count == names.length) {
                System.out.println("Student list is full!");
                break;
            }

            System.out.print("Add another student? (yes/no): ");
            String answer = sc.next();

            if (answer.equalsIgnoreCase("no")) {
                break;
            }
        }
    }

    // View report
    public static void viewReport() {

        if (count == 0) {
            System.out.println("\nNo students added yet!");
            return;
        }

        System.out.println("\n===== STUDENT REPORT =====");

        double total = 0;
        double highest = marks[0];
        double lowest = marks[0];

        String topper = names[0];
        String lowestStudent = names[0];

        for (int i = 0; i < count; i++) {

            String grade;

            if (marks[i] >= 90)
                grade = "A+";
            else if (marks[i] >= 80)
                grade = "A";
            else if (marks[i] >= 70)
                grade = "B";
            else if (marks[i] >= 60)
                grade = "C";
            else
                grade = "F";

            System.out.println(
                    names[i] +
                    " | Marks: " + marks[i] +
                    " | Grade: " + grade);

            total += marks[i];

            if (marks[i] > highest) {
                highest = marks[i];
                topper = names[i];
            }

            if (marks[i] < lowest) {
                lowest = marks[i];
                lowestStudent = names[i];
            }
        }

        System.out.println("\nAverage Marks: " + (total / count));
        System.out.println("Highest Marks: " + highest + " (" + topper + ")");
        System.out.println("Lowest Marks: " + lowest + " (" + lowestStudent + ")");
    }

    // Search student
    public static void searchStudent() {

        if (count == 0) {
            System.out.println("\nNo students added yet!");
            return;
        }

        System.out.print("\nEnter student name to search: ");
        String searchName = sc.next();

        boolean found = false;

        for (int i = 0; i < count; i++) {

            if (names[i].equalsIgnoreCase(searchName)) {

                String grade;

                if (marks[i] >= 90)
                    grade = "A+";
                else if (marks[i] >= 80)
                    grade = "A";
                else if (marks[i] >= 70)
                    grade = "B";
                else if (marks[i] >= 60)
                    grade = "C";
                else
                    grade = "F";

                System.out.println("\nStudent Found!");
                System.out.println("Name  : " + names[i]);
                System.out.println("Marks : " + marks[i]);
                System.out.println("Grade : " + grade);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Student not found!");
        }
    }
}