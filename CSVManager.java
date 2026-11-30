import java.io.*;
import java.util.ArrayList;

public class CSVManager {

    public static void saveStudents(ArrayList<Student> students) {

       try (FileWriter writer = new FileWriter("students.csv")) {
            writer.write("ID,Name,Subject,Marks\n");

            for (Student s : students) {

                if (s.getGrades().isEmpty()) {
                    writer.write(s.getId() + "," + s.getName() + ",,\n");
                }

                for (String subject : s.getGrades().keySet()) {

                    writer.write(
                        s.getId() + "," +
                        s.getName() + "," +
                        subject + "," +
                        s.getGrades().get(subject) + "\n"
                    );
                }
            }

            
            System.out.println("Data saved successfully!");

        } catch (IOException e) {
            System.out.println("Error saving data: " + e.getMessage());
        }
    }

    public static void loadStudents(ArrayList<Student> students) {

        try (BufferedReader reader =
        new BufferedReader(new FileReader("students.csv"))) {

            String line;
            reader.readLine();

           while ((line = reader.readLine()) != null) {

    String[] data = line.split(",", -1);

    if (data.length != 4) {
        System.out.println("Invalid CSV row skipped: " + line);
        continue;
    }

    try {

        if (data[0].trim().isEmpty() || data[1].trim().isEmpty()) {
            System.out.println("Invalid ID or Name. Row skipped!");
            continue;
        }

        int id = Integer.parseInt(data[0].trim());
        String name = data[1].trim();

        if (id <= 0) {
            System.out.println("Invalid ID. Row skipped!");
            continue;
        }

        String subject = data[2].trim();
        String marksText = data[3].trim();

        Double marks = null;

        if (!subject.isEmpty() && !marksText.isEmpty()) {

            marks = Double.parseDouble(marksText);

            if (!Double.isFinite(marks) || marks < 0 || marks > 100) {
                System.out.println("Invalid marks. Row skipped!");
                continue;
            }

        } else if (!subject.isEmpty() || !marksText.isEmpty()) {

            System.out.println("Invalid Subject or Marks. Row skipped!");
            continue;
        }

        Student student = null;

        for (Student s : students) {
            if (s.getId() == id) {
                student = s;
                break;
            }
        }

        if (student == null) {
            student = new Student(id, name);
            students.add(student);
        }

        if (marks != null) {
            student.setGrade(subject, marks);
        }

    } catch (IllegalArgumentException e) {

        System.out.println("Invalid CSV row skipped: " + line);
    }
}


        } catch (IOException e) {
    System.out.println("Error reading CSV file: " + e.getMessage());

} catch (NumberFormatException e) {
    System.out.println("Invalid data found in CSV file!");

} catch (IllegalArgumentException e) {
    System.out.println("Invalid student data: " + e.getMessage());
}
    }
}