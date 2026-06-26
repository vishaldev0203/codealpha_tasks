import java.util.ArrayList;
import java.util.Scanner;

public class StudentGradeTracker {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ArrayList<String> studentNames = new ArrayList<>();
        ArrayList<Integer> studentGrades = new ArrayList<>();

        System.out.print("Enter the number of students: ");
        int n = sc.nextInt();
        sc.nextLine(); // consume newline

        for (int i = 0; i < n; i++) {
            System.out.println("\nStudent " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter grade: ");
            int grade = sc.nextInt();
            sc.nextLine();

            studentNames.add(name);
            studentGrades.add(grade);
        }

        int total = 0;
        int highest = studentGrades.get(0);
        int lowest = studentGrades.get(0);
        String highestStudent = studentNames.get(0);
        String lowestStudent = studentNames.get(0);

        for (int i = 0; i < studentGrades.size(); i++) {
            int grade = studentGrades.get(i);
            total += grade;

            if (grade > highest) {
                highest = grade;
                highestStudent = studentNames.get(i);
            }

            if (grade < lowest) {
                lowest = grade;
                lowestStudent = studentNames.get(i);
            }
        }

        double average = (double) total / studentGrades.size();

        // Summary Report
        System.out.println("\n===== STUDENT GRADE REPORT =====");
        System.out.println("Student Details:");

        for (int i = 0; i < studentNames.size(); i++) {
            System.out.println(studentNames.get(i) + " : " + studentGrades.get(i));
        }

        System.out.println("\nAverage Score : " + average);
        System.out.println("Highest Score : " + highest + " (" + highestStudent + ")");
        System.out.println("Lowest Score  : " + lowest + " (" + lowestStudent + ")");

        sc.close();
    }
}
