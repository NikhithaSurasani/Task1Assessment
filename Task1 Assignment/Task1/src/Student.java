import java.util.Arrays;

public class Student implements Gradable, Comparable<Student> {

    private int id;
    private String name;
    private int[] marks;

    public Student(int id, String name, int[] marks) {
        this.id = id;
        this.name = name;

        if (marks == null || marks.length != 5) {
            throw new IllegalArgumentException("Please provide marks for exactly 5 subjects.");
        }

        for (int m : marks) {
            if (m < 0 || m > 100) {
                throw new IllegalArgumentException("Marks should be between 0 and 100.");
            }
        }
        this.marks = marks;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int[] getMarks() {
        return marks;
    }

    public int getTotalMarks() {
        int total = 0;
        for (int m : marks) {
            total += m;
        }
        return total;
    }

    @Override
    public double calculatePercentage() {
        return getTotalMarks() / 5.0;
    }

    @Override
    public String calculateGrade() {
        double p = calculatePercentage();
        if (p >= 80) return "A";
        if (p >= 60) return "B";
        if (p >= 40) return "C";
        return "F";
    }

    @Override
    public int compareTo(Student other) {
        // higher percentage should come first
        return Double.compare(other.calculatePercentage(), this.calculatePercentage());
    }

    @Override
    public String toString() {
        return "ID=" + id +
                ", Name=" + name +
                ", Marks=" + Arrays.toString(marks) +
                ", Percentage=" + calculatePercentage() +
                ", Grade=" + calculateGrade();
    }
}