
import java.util.HashMap;
import java.util.Map;

public class Student {

    // Private attributes
    private int id;
    private String name;
    private Map<String, Double> grades;

    // Constructor
   public Student(int id, String name) {
    if (id <= 0) {
        throw new IllegalArgumentException("Student ID must be positive");
    }

    if (name == null || name.trim().isEmpty()) {
        throw new IllegalArgumentException("Name cannot be empty");
    }

    this.id = id;
    this.name = name;
    this.grades = new HashMap<>();
}

    // Getter for ID
    public int getId() {
        return id;
    }
   public void setId(int id) {

    if (id <= 0) {
        throw new IllegalArgumentException("Student ID must be positive");
    }

    this.id = id;
}

    // Getter for Name
    public String getName() {
        return name;
    }

    // Setter for Name
    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Name cannot be empty");
        }
        this.name = name;
    }

    // Getter for Grades
    public Map<String, Double> getGrades() {
        return new HashMap<>(grades);
    }

    // Method to record marks
   public void setGrade(String subject, double score) {

    if (subject == null || subject.trim().isEmpty()) {
        throw new IllegalArgumentException("Subject cannot be empty");
    }

    if (!Double.isFinite(score) || score < 0 || score > 100) {
        throw new IllegalArgumentException("Marks must be between 0 and 100");
    }

    grades.put(subject, score);
}
}