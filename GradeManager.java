import java.util.ArrayList;
import java.util.Scanner;

public class GradeManager {

    private static ArrayList<Student> students = new ArrayList<>();
    private static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice = 0;
        CSVManager.loadStudents(students);

        do {
            System.out.println("\n===== STUDENT GRADE MANAGEMENT SYSTEM =====");
            System.out.println("1. Add Student");
            System.out.println("2. Record Marks");
            System.out.println("3. Display Students");
            System.out.println("4. Class Average & Median");
            System.out.println("5. Update Student Details");
            System.out.println("6. Generate Report Card");
            System.out.println("7. Exit");

          System.out.print("Enter your choice: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter a number.");
    sc.nextLine();
    continue;
}

choice = sc.nextInt();
sc.nextLine();

            switch (choice) {
                case 1: addStudent(); break;
                case 2: recordMarks(); break;
                case 3: displayStudents(); break;
                case 4: classAverageMedian(); break;
                case 5: updateStudent(); break;
                case 6: generateReportCard(); break;
                case 7: System.out.println("Thank you!"); break;
                default:
    System.out.println("Invalid choice! Please select 1 to 7.");
    break;
            }

       } while (choice != 7);
    }

    // Add Student
    private static void addStudent() {

        System.out.print("Enter Student ID: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter numbers only.");
    sc.nextLine();
    return;
}

int id = sc.nextInt();
sc.nextLine();
        if (id <= 0) {
    System.out.println("Student ID must be positive!");
    return;
}
        if (findStudent(id) != null) {
    System.out.println("Student ID already exists!");
    return;
}

        System.out.print("Enter Student Name: ");
String name = sc.nextLine();

if (name.trim().isEmpty()) {
    System.out.println("Student Name cannot be empty!");
    return;
}

        Student student = new Student(id, name);
        students.add(student);
        CSVManager.saveStudents(students);

        System.out.println("Student added successfully!");
    }

    // Record Marks
    private static void recordMarks() {

        System.out.print("Enter Student ID: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter numbers only.");
    sc.nextLine();
    return;
}

int id = sc.nextInt();
sc.nextLine();
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();

       System.out.print("Enter Marks: ");

if (!sc.hasNextDouble()) {
    System.out.println("Invalid input! Please enter numeric marks.");
    sc.nextLine();
    return;
}

double marks = sc.nextDouble();
sc.nextLine();

        try {
            student.setGrade(subject, marks);
            CSVManager.saveStudents(students);
            System.out.println("Marks recorded successfully!");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    // Find Student
    private static Student findStudent(int id) {

        for (Student s : students) {
            if (s.getId() == id) {
                return s;
            }
        }

        return null;
    }

    // Check ID Availability
    private static boolean isIdAvailable(int id, Student currentStudent) {

        for (Student s : students) {
            if (s.getId() == id && s != currentStudent) {
                return false;
            }
        }

        return true;
    }

    // Display Students
    private static void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students available.");
            return;
        }

        for (Student s : students) {
            System.out.println("\nStudent ID: " + s.getId());
            System.out.println("Name: " + s.getName());
            System.out.println("Grades: " + s.getGrades());
        }
    }

    // Class Average & Median
    private static void classAverageMedian() {

        System.out.print("Enter Subject: ");
        String subject = sc.nextLine();
        if (subject.trim().isEmpty()) {
    System.out.println("Subject cannot be empty!");
    return;
}

        ArrayList<Double> marksList = new ArrayList<>();

        for (Student s : students) {
            Double marks = s.getGrades().get(subject);

            if (marks != null) {
                marksList.add(marks);
            }
        }

        if (marksList.isEmpty()) {
            System.out.println("No marks available for this subject!");
            return;
        }

        double total = 0;

        for (double marks : marksList) {
            total += marks;
        }

        double average = total / marksList.size();

        java.util.Collections.sort(marksList);

        int n = marksList.size();
        double median;

        if (n % 2 == 0) {
            median = (marksList.get(n / 2 - 1)
                    + marksList.get(n / 2)) / 2.0;
        } else {
            median = marksList.get(n / 2);
        }

        System.out.println("Average: " + average);
        System.out.println("Median: " + median);
    }

    // Update Student Details
    private static void updateStudent() {

       System.out.print("Enter Current Student ID: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter numbers only.");
    sc.nextLine();
    return;
}

int id = sc.nextInt();
sc.nextLine();

        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

       System.out.print("Enter New Student ID: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter numbers only.");
    sc.nextLine();
    return;
}

int newId = sc.nextInt();
sc.nextLine();
        if (newId <= 0) {
    System.out.println("Student ID must be positive!");
    return;
}

        if (!isIdAvailable(newId, student)) {
            System.out.println("This Student ID already exists!");
            return;
        }

        System.out.print("Enter New Name: ");
        String name = sc.nextLine();
        if (name.trim().isEmpty()) {
    System.out.println("Error: Name cannot be empty");
    return;
}

        try {
            System.out.print("Enter Subject: ");
            String subject = sc.nextLine();

           System.out.print("Enter New Marks: ");

if (!sc.hasNextDouble()) {
    System.out.println("Invalid input! Please enter numeric marks.");
    sc.nextLine();
    return;
}

double marks = sc.nextDouble();
sc.nextLine();

           student.setGrade(subject, marks);
student.setName(name);
student.setId(newId);

CSVManager.saveStudents(students);

            System.out.println("Student details updated successfully!");

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
        // Generate Report Card
    private static void generateReportCard() {

        System.out.print("Enter Student ID: ");

if (!sc.hasNextInt()) {
    System.out.println("Invalid input! Please enter numbers only.");
    sc.nextLine();
    return;
}

int id = sc.nextInt();
sc.nextLine();
        Student student = findStudent(id);

        if (student == null) {
            System.out.println("Student not found!");
            return;
        }

        System.out.println("\n===== STUDENT REPORT CARD =====");

        System.out.println("Student ID: " + student.getId());
        System.out.println("Student Name: " + student.getName());

        double total = 0;

       System.out.println("\n--------------------------------");
System.out.printf("%-15s %10s%n", "Subject", "Marks");
System.out.println("--------------------------------");

for (String subject : student.getGrades().keySet()) {

    double marks = student.getGrades().get(subject);

    System.out.printf("%-15s %10.2f%n", subject, marks);

    total += marks;
}

System.out.println("--------------------------------");
        int totalSubjects = student.getGrades().size();

        if (totalSubjects == 0) {
            System.out.println("No marks available!");
            return;
        }

        double percentage = total / totalSubjects;
        double gpa = percentage / 10.0;
        

       System.out.println("Total Marks: " + String.format("%.2f", total));
       System.out.println("Percentage: " + String.format("%.2f", percentage) + "%");
       System.out.println("GPA: " + String.format("%.2f", gpa) + " / 10.0");
        if (percentage >= 90) {
            System.out.println("Grade: A");
        } else if (percentage >= 75) {
            System.out.println("Grade: B");
        } else if (percentage >= 60) {
            System.out.println("Grade: C");
        } else if (percentage >= 40) {
            System.out.println("Grade: D");
        } else {
            System.out.println("Grade: F");
        }
    }
}