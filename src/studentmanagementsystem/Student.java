package studentmanagementsystem;

public class Student {

    public String username;
    public String password;
    public String name;
    public int rollNo;
    public String course;
    public double mark;
    public String grade;

    public Student(String username, String password, String name,
                   int rollNo, String course, double mark, String grade) {

        this.username = username;
        this.password = password;
        this.name = name;
        this.rollNo = rollNo;
        this.course = course;
        this.mark = mark;
        this.grade = grade;
    }

    public void displayStudent() {

        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
        System.out.println("Mark: " + mark);
        System.out.println("Grade: " + grade);
    }

    public void displayProfile() {

        System.out.println("\n--- Student Profile ---");
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + rollNo);
        System.out.println("Course: " + course);
    }

    public void displayMark() {

        System.out.println("\n--- Mark Details ---");
        System.out.println("Name: " + name);
        System.out.println("Mark: " + mark);
        System.out.println("Grade: " + grade);
    }
}