import java.util.*;

class Student {
    private int rollNo;
    private String name;
    private String course;
    private double marks;
    private char grade;

    public Student(int rollNo, String name, String course, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
        calculateGrade();
    }

    private void calculateGrade() {
        if (marks >= 90) grade = 'A';
        else if (marks >= 75) grade = 'B';
        else if (marks >= 60) grade = 'C';
        else grade = 'D';
    }

    public int getRollNo() {
        return rollNo;
    }

    public void updateCourse(String course) {
        this.course = course;
    }

    public void display() {
        System.out.println("Roll No: " + rollNo);
        System.out.println("Name: " + name);
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("Grade: " + grade);
        System.out.println("-----------------------------");
    }
}

class StudentManager {
    private Map<Integer, Student> students = new HashMap<>();
    private Scanner sc = new Scanner(System.in);

    public void addStudent() {
        try {
            System.out.print("Enter Roll No: ");
            int roll = Integer.parseInt(sc.nextLine());

            if (students.containsKey(roll)) {
                System.out.println("Student with this roll number already exists.");
                return;
            }

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Course: ");
            String course = sc.nextLine();

            System.out.print("Enter Marks: ");
            double marks = Double.parseDouble(sc.nextLine());

            Student s = new Student(roll, name, course, marks);
            students.put(roll, s);

            System.out.println("Student added successfully.");

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public void displayAll() {
        if (students.isEmpty()) {
            System.out.println("No students found.");
            return;
        }
        for (Student s : students.values()) {
            s.display();
        }
    }

    public void updateStudent() {
        try {
            System.out.print("Enter Roll No to update course: ");
            int roll = Integer.parseInt(sc.nextLine());

            Student s = students.get(roll);
            if (s == null) {
                System.out.println("No student found with this roll number.");
                return;
            }

            System.out.print("Enter new Course: ");
            String course = sc.nextLine();
            s.updateCourse(course);

            System.out.println("Course updated.");

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }

    public void deleteStudent() {
        try {
            System.out.print("Enter Roll No to delete: ");
            int roll = Integer.parseInt(sc.nextLine());

            if (students.remove(roll) != null) {
                System.out.println("Student deleted.");
            } else {
                System.out.println("No student found with this roll number.");
            }

        } catch (Exception e) {
            System.out.println("Invalid input.");
        }
    }
}

public class StudentManagerApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();

        while (true) {
            System.out.println("\nStudent Manager App");
            System.out.println("1. Add Student");
            System.out.println("2. Display All Students");
            System.out.println("3. Update Student Course");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            String input = sc.nextLine();
            int choice;
            try {
                choice = Integer.parseInt(input);
            } catch (Exception e) {
                System.out.println("Invalid choice.");
                continue;
            }

            switch (choice) {
                case 1:
                    manager.addStudent();
                    break;
                case 2:
                    manager.displayAll();
                    break;
                case 3:
                    manager.updateStudent();
                    break;
                case 4:
                    manager.deleteStudent();
                    break;
                case 5:
                    System.out.println("Exiting application.");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}
