import java.io.*;
import java.util.*;

class Student implements Serializable {
    int rollNo;
    String name;
    String course;
    int marks;

    public Student(int rollNo, String name, String course, int marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return rollNo + "\t" + name + "\t" + course + "\t" + marks;
    }
}

public class StudentManagementSystem {
    static Scanner sc = new Scanner(System.in);
    static List<Student> students = new ArrayList<>();
    static final String FILE_NAME = "students.dat";

    public static void main(String[] args) {
        loadFromFile();
        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add New Student");
            System.out.println("2. Update Student Details");
            System.out.println("3. Delete Student");
            System.out.println("4. Search Student by Roll Number");
            System.out.println("5. Display All Students");
            System.out.println("6. Display Top Scorer in Each Course");
            System.out.println("7. Display Average Marks per Course");
            System.out.println("8. Exit");
            System.out.println("=====================================");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStudent();
                case 2 -> updateStudent();
                case 3 -> deleteStudent();
                case 4 -> searchStudent();
                case 5 -> displayAllStudents();
                case 6 -> displayTopScorers();
                case 7 -> displayAverageMarks();
                case 8 -> {
                    saveToFile();
                    System.out.println("Exiting...!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid Choice! Try again.");
            }
        }
    }

    static void addStudent() {
        System.out.print("Enter Roll Number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Course: ");
        String course = sc.nextLine();
        System.out.print("Enter Marks: ");
        int marks = sc.nextInt();

        students.add(new Student(rollNo, name, course, marks));
        System.out.println("Student added successfully!");
    }

    static void updateStudent() {
        System.out.print("Enter Roll Number to update: ");
        int rollNo = sc.nextInt();
        sc.nextLine();
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.print("Enter new Name: ");
                s.name = sc.nextLine();
                System.out.print("Enter new Course: ");
                s.course = sc.nextLine();
                System.out.print("Enter new Marks: ");
                s.marks = sc.nextInt();
                System.out.println("Student updated successfully!");
                return;
            }
        }
        System.out.println("Student not found!");
    }

    static void deleteStudent() {
        System.out.print("Enter Roll Number to delete: ");
        int rollNo = sc.nextInt();
        if (students.removeIf(s -> s.rollNo == rollNo)) {
            System.out.println("Student deleted successfully!");
        } else {
            System.out.println("Student not found!");
        }
    }

    static void searchStudent() {
        System.out.print("Enter Roll Number to search: ");
        int rollNo = sc.nextInt();
        for (Student s : students) {
            if (s.rollNo == rollNo) {
                System.out.println("Roll\tName\tCourse\tMarks");
                System.out.println(s);
                return;
            }
        }
        System.out.println("Student not found!");
    }

    static void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("No students to display!");
            return;
        }
        System.out.println("Roll\tName\tCourse\tMarks");
        students.sort(Comparator.comparingInt(s -> s.marks));
        for (Student s : students) {
            System.out.println(s);
        }
    }

    static void displayTopScorers() {
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }
        Map<String, Student> topScorers = new HashMap<>();
        for (Student s : students) {
            topScorers.putIfAbsent(s.course, s);
            if (s.marks > topScorers.get(s.course).marks) {
                topScorers.put(s.course, s);
            }
        }
        System.out.println("Top Scorers:");
        System.out.println("Course\tRoll\tName\tMarks");
        for (String course : topScorers.keySet()) {
            Student s = topScorers.get(course);
            System.out.println(course + "\t" + s.rollNo + "\t" + s.name + "\t" + s.marks);
        }
    }

    static void displayAverageMarks() {
        if (students.isEmpty()) {
            System.out.println("No students available!");
            return;
        }
        Map<String, List<Integer>> courseMarks = new HashMap<>();
        for (Student s : students) {
            courseMarks.computeIfAbsent(s.course, k -> new ArrayList<>()).add(s.marks);
        }
        System.out.println("Average Marks per Course:");
        for (String course : courseMarks.keySet()) {
            List<Integer> marks = courseMarks.get(course);
            double avg = marks.stream().mapToInt(Integer::intValue).average().orElse(0);
            System.out.println(course + ": " + avg);
        }
    }

    static void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("Error saving data!");
        }
    }

    static void loadFromFile() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(FILE_NAME))) {
            students = (ArrayList<Student>) ois.readObject();
        } catch (Exception e) {
            students = new ArrayList<>();
        }
    }
}
