package ui;

import model.Student;
import service.StudentService;
import java.util.List;
import java.util.Scanner;

public class MainMenu {
    private StudentService service = new StudentService();
    private Scanner scanner = new Scanner(System.in);

    public void start() {
        while (true) {
            System.out.println("\n==== Student Record Management ====");
            System.out.println("1. Add Student");
            System.out.println("2. Delete Student");
            System.out.println("3. Update Student");
            System.out.println("4. Search by ID");
            System.out.println("5. Search by Name");
            System.out.println("6. List All Students");
            System.out.println("7. Undo Last Operation");
            System.out.println("8. Analytics Dashboard");
            System.out.println("9. Performance Analyzer");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine();
            switch (choice) {
                case 1: addStudent(); break;
                case 2: deleteStudent(); break;
                case 3: updateStudent(); break;
                case 4: searchById(); break;
                case 5: searchByName(); break;
                case 6: listAll(); break;
                case 7: undo(); break;
                case 8: analyticsDashboard(); break;
                case 9: performanceAnalyzerMenu(); break;
                case 0: System.out.println("Goodbye!"); return;
                default: System.out.println("Invalid option.");
            }
        }
    }

    private void performanceAnalyzerMenu() {
        System.out.println("\n--- Performance Analyzer ---");
        System.out.println("1. Search by ID (HashMap)");
        System.out.println("2. Search by Name (LinkedList)");
        System.out.println("3. Sort by Marks (Merge Sort)");
        System.out.print("Choose option: ");
        int opt = scanner.nextInt();
        scanner.nextLine();
        switch (opt) {
            case 1: performanceSearchById(); break;
            case 2: performanceSearchByName(); break;
            case 3: performanceSortByMarks(); break;
            default: System.out.println("Invalid option.");
        }
    }

    private void performanceSearchById() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        service.PerformanceAnalyzer_measure(
            "Search using HashMap", "O(1)",
            () -> service.searchById(id)
        );
    }

    private void performanceSearchByName() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        service.PerformanceAnalyzer_measure(
            "Search using LinkedList", "O(n)",
            () -> service.searchByName(name)
        );
    }

    private void performanceSortByMarks() {
        List<Student> all = service.getAllStudents();
        service.PerformanceAnalyzer_measure(
            "Sort by Marks (Merge Sort)", "O(n log n)",
            () -> {
                all.sort(java.util.Comparator.comparingDouble(Student::getMarks));
                return all;
            }
        );
    }

    private void analyticsDashboard() {
        List<Student> all = service.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students.");
            return;
        }
        double avg = service.AnalyticsDashboard_average(all);
        double med = service.AnalyticsDashboard_median(all);
        double high = service.AnalyticsDashboard_highest(all);
        double low = service.AnalyticsDashboard_lowest(all);
        double passPct = service.AnalyticsDashboard_passPercentage(all, 40.0); // assuming 40 is pass mark
        System.out.println("\n--- Analytics Dashboard ---");
        System.out.printf("Average Marks: %.2f\n", avg);
        System.out.printf("Median Marks: %.2f\n", med);
        System.out.printf("Highest Marks: %.2f\n", high);
        System.out.printf("Lowest Marks: %.2f\n", low);
        System.out.printf("Pass Percentage: %.2f%%\n", passPct);
    }

    private void addStudent() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Enter Marks: ");
        double marks = scanner.nextDouble();
        System.out.print("Enter GPA: ");
        double gpa = scanner.nextDouble();
        scanner.nextLine();
        Student s = new Student(id, name, marks, gpa);
        service.addStudent(s);
        System.out.println("Student added.");
    }

    private void deleteStudent() {
        System.out.print("Enter ID to delete: ");
        String id = scanner.nextLine();
        if (service.deleteStudent(id)) {
            System.out.println("Deleted.");
        } else {
            System.out.println("Not found.");
        }
    }

    private void updateStudent() {
        System.out.print("Enter ID to update: ");
        String id = scanner.nextLine();
        System.out.print("Enter new Marks: ");
        double marks = scanner.nextDouble();
        System.out.print("Enter new GPA: ");
        double gpa = scanner.nextDouble();
        scanner.nextLine();
        if (service.updateStudent(id, marks, gpa)) {
            System.out.println("Updated.");
        } else {
            System.out.println("Not found.");
        }
    }

    private void searchById() {
        System.out.print("Enter ID: ");
        String id = scanner.nextLine();
        Student s = service.searchById(id);
        if (s != null) {
            System.out.println(s);
        } else {
            System.out.println("Not found.");
        }
    }

    private void searchByName() {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        List<Student> found = service.searchByName(name);
        if (found.isEmpty()) {
            System.out.println("Not found.");
        } else {
            found.forEach(System.out::println);
        }
    }

    private void listAll() {
        List<Student> all = service.getAllStudents();
        if (all.isEmpty()) {
            System.out.println("No students.");
        } else {
            all.forEach(System.out::println);
        }
    }

    private void undo() {
        if (service.undo()) {
            System.out.println("Undo successful.");
        } else {
            System.out.println("Nothing to undo.");
        }
    }

    public static void main(String[] args) {
        new MainMenu().start();
    }
}
