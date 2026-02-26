import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class StudentFileUtil {

    public static void saveToFile(List<Student> students, String fileName) {
        if (students == null || students.isEmpty()) {
            System.out.println("No student data to save.");
            return;
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {

            for (Student s : students) {
                writer.write(s.getId() + "," + s.getName());
                for (int m : s.getMarks()) {
                    writer.write("," + m);
                }
                writer.newLine();
            }

            System.out.println("Data saved successfully to " + fileName);

        } catch (IOException e) {
            System.out.println("Failed to save data to file: " + e.getMessage());
        }
    }

    public static List<Student> readFromFile(String fileName) {
        List<Student> list = new ArrayList<>();
        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("File not found. Please save data first.");
            return list;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;

            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",");

                int id = Integer.parseInt(parts[0]);
                String name = parts[1];

                int[] marks = new int[5];
                for (int i = 0; i < 5; i++) {
                    marks[i] = Integer.parseInt(parts[i + 2]);
                }

                list.add(new Student(id, name, marks));
            }

            System.out.println("Data loaded successfully from " + fileName);

        } catch (Exception e) {
            System.out.println("Error while reading file: " + e.getMessage());
        }

        return list;
    }
}