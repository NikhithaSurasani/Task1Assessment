import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.Arrays;

public class StudentGradeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        List<Student> students = new ArrayList<>();

        while (true) {
            System.out.println("\n--- Student Grade Management ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Sort by Percentage (Descending)");
            System.out.println("4. Save to File");
            System.out.println("5. Load from File");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    try {
                        System.out.print("Enter ID: ");
                        int id = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Name: ");
                        String name = sc.nextLine();

                        int[] marks = new int[5];
                        for (int i = 0; i < 5; i++) {
                            System.out.print("Enter marks for subject " + (i + 1) + ": ");
                            marks[i] = sc.nextInt();
                        }

                        students.add(new Student(id, name, marks));
                        System.out.println("Student added successfully.");

                    } catch (Exception e) {
                        System.out.println("Invalid input:The marks should be between 0 and 100.");
                        sc.nextLine();
                    }
                    break;

                case 2:
                    if (students.isEmpty()) {
                        System.out.println("No students available.");
                    } else {
                        System.out.println("\n--- Student List ---");
                        for (Student s : students) {
                            System.out.println("ID        : " + s.getId());
                            System.out.println("Name      : " + s.getName());
                            System.out.println("Marks     : " + Arrays.toString(s.getMarks()));
                            System.out.println("Percentage: " + s.calculatePercentage());
                            System.out.println("Grade     : " + s.calculateGrade());
                            System.out.println("---------------------------");
                        }
                    }
                    break;

                case 3:
                    if (students.size() > 1) {
                        Collections.sort(students);
                        System.out.println("Students sorted by percentage (highest first).");
                    } else {
                        System.out.println("Not enough students to sort.");
                    }
                    break;

                case 4:
                    StudentFileUtil.saveToFile(students, "students.txt");
                    break;

                case 5:
                    students = StudentFileUtil.readFromFile("students.txt");
                    break;

                case 6:
                    System.out.println("Thank you. Exiting program.");
                    return;

                default:
                    System.out.println("Please enter a valid option.");
            }
        }
    }
}