package studentmanagementsystem;

import java.util.ArrayList;
import java.util.Scanner;
import studentmanagementsystem.Student;
import studentmanagementsystem.StudentManagementSystem;
public class StudentManagementSystem {

    public static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Teacher login details
    static final String TEACHER_USERNAME = "teacher";
    static final String TEACHER_PASSWORD = "1234";

    public static void main(String[] args) {

        // Sample students for testing
        students.add(new Student(
                "student1", "1111", "Asna", 8, "CSE", 85, "A"
        ));

        students.add(new Student(
                "student2", "2222", "Avani", 10, "CSE", 92, "A+"
        ));

        login();
    }

    // ================= LOGIN =================

    public static void login() {

        while (true) {

            System.out.println("\n================================");
            System.out.println("     STUDENT MANAGEMENT SYSTEM");
            System.out.println("================================");

            System.out.print("Username: ");
            String username = sc.nextLine();

            System.out.print("Password: ");
            String password = sc.nextLine();

            // Teacher login
            if (username.equals(TEACHER_USERNAME)
                    && password.equals(TEACHER_PASSWORD)) {

                System.out.println("\nTeacher login successful!");
                teacherMenu();
                return;
            }

            // Student login
            for (Student student : students) {

                if (student.username.equals(username)
                        && student.password.equals(password)) {

                    System.out.println("\nStudent login successful!");
                    studentMenu(student);
                    return;
                }
            }

            System.out.println("\nInvalid username or password!");
            System.out.println("Please try again.\n");
        }
    }

    // ================= TEACHER MENU =================

    public static void teacherMenu() {

        int choice;

        do {

            System.out.println("\n========== TEACHER DASHBOARD ==========");
            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.println("=======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    System.out.println("Exiting program...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (true);
    }

    // ================= ADD STUDENT =================

    public static void addStudent() {

        System.out.println("\n---------- ADD STUDENT ----------");

        System.out.print("Enter username: ");
        String username = sc.nextLine();

        System.out.print("Enter password: ");
        String password = sc.nextLine();

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter course: ");
        String course = sc.nextLine();

        System.out.print("Enter mark: ");
        double mark = sc.nextDouble();
        sc.nextLine();

        String grade = calculateGrade(mark);

        Student student = new Student(
                username,
                password,
                name,
                rollNo,
                course,
                mark,
                grade
        );

        students.add(student);

        System.out.println("\nStudent added successfully!");
        System.out.println("Grade: " + grade);
    }

    // ================= VIEW STUDENTS =================

    public static void viewStudents() {

        if (students.isEmpty()) {
            System.out.println("\nNo students found.");
            return;
        }

        System.out.println("\n========== ALL STUDENTS ==========");

        for (Student student : students) {
            student.displayStudent();
            System.out.println("----------------------------------");
        }
    }

    // ================= UPDATE STUDENT =================

    public static void updateStudent() {

        System.out.print("\nEnter roll number to update: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        for (Student student : students) {

            if (student.rollNo == rollNo) {

                System.out.print("Enter new name: ");
                student.name = sc.nextLine();

                System.out.print("Enter new course: ");
                student.course = sc.nextLine();

                System.out.print("Enter new mark: ");
                student.mark = sc.nextDouble();
                sc.nextLine();

                student.grade = calculateGrade(student.mark);

                System.out.println("\nStudent updated successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ================= DELETE STUDENT =================

    public static void deleteStudent() {

        System.out.print("\nEnter roll number to delete: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        for (Student student : students) {

            if (student.rollNo == rollNo) {

                students.remove(student);

                System.out.println("Student deleted successfully!");
                return;
            }
        }

        System.out.println("Student not found!");
    }

    // ================= STUDENT MENU =================

    public static void studentMenu(Student student) {

        int choice;

        do {

            System.out.println("\n========== STUDENT DASHBOARD ==========");
            System.out.println("1. View Profile");
            System.out.println("2. View Mark");
            System.out.println("3. Logout");
            System.out.println("=======================================");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    student.displayProfile();
                    break;

                case 2:
                    student.displayMark();
                    break;

                case 3:
                    System.out.println("Logged out successfully!");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (true);
    }

    // ================= GRADE =================

    public static String calculateGrade(double mark) {

        if (mark >= 90) {
            return "A+";
        } else if (mark >= 80) {
            return "A";
        } else if (mark >= 70) {
            return "B+";
        } else if (mark >= 60) {
            return "B";
        } else if (mark >= 50) {
            return "C";
        } else {
            return "F";
        }
    }
}
