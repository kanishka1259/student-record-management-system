

package service;

import dsa.*;
import model.Student;
import java.util.ArrayList;
import java.util.List;

public class StudentService {
    private StudentLinkedList studentList = new StudentLinkedList();
    private StudentHashMap studentMap = new StudentHashMap();
    private StudentBST studentBST = new StudentBST();
    private StudentMaxHeap studentHeap = new StudentMaxHeap(1000); // adjust as needed
    private OperationStack undoStack = new OperationStack();

    public StudentService() {
        loadFromFile();
    }

    // Performance analyzer helpers for UI
    public <T> T PerformanceAnalyzer_measure(String op, String complexity, service.PerformanceAnalyzer.RunnableWithResult<T> action) {
        return service.PerformanceAnalyzer.measure(op, complexity, action);
    }
    public void PerformanceAnalyzer_measure(String op, String complexity, Runnable action) {
        service.PerformanceAnalyzer.measure(op, complexity, action);
    }
    // Analytics dashboard helpers for UI
    public double AnalyticsDashboard_average(List<Student> students) {
        return service.AnalyticsDashboard.average(students);
    }
    public double AnalyticsDashboard_median(List<Student> students) {
        return service.AnalyticsDashboard.median(students);
    }
    public double AnalyticsDashboard_highest(List<Student> students) {
        return service.AnalyticsDashboard.highest(students);
    }
    public double AnalyticsDashboard_lowest(List<Student> students) {
        return service.AnalyticsDashboard.lowest(students);
    }
    public double AnalyticsDashboard_passPercentage(List<Student> students, double passMark) {
        return service.AnalyticsDashboard.passPercentage(students, passMark);
    }

    // Add student to all structures
    public void addStudent(Student student) {
        studentList.add(student);
        studentMap.put(student.getId(), student);
        studentBST.insert(student);
        studentHeap.insert(student);
        undoStack.push(new OperationStack.Operation(OperationStack.Operation.Type.ADD, null, student));
        saveToFile();
    }

    // Delete student by ID
    public boolean deleteStudent(String id) {
        Student toDelete = studentMap.get(id);
        if (toDelete == null) return false;
        boolean removedList = studentList.removeById(id);
        boolean removedMap = studentMap.remove(id);
        // BST/Heap removal not implemented for brevity
        if (removedList && removedMap) {
            undoStack.push(new OperationStack.Operation(OperationStack.Operation.Type.DELETE, toDelete, null));
            saveToFile();
            return true;
        }
        return false;
    }

    // Update student marks/GPA
    public boolean updateStudent(String id, double marks, double gpa) {
        Student student = studentMap.get(id);
        if (student == null) return false;
        Student before = new Student(student.getId(), student.getName(), student.getMarks(), student.getGpa());
        student.setMarks(marks);
        student.setGpa(gpa);
        // BST/Heap update not implemented for brevity
        undoStack.push(new OperationStack.Operation(OperationStack.Operation.Type.UPDATE, before, student));
        saveToFile();
        return true;
    }

    // Search by ID
    public Student searchById(String id) {
        return studentMap.get(id);
    }

    // Search by name (linear)
    public List<Student> searchByName(String name) {
        List<Student> result = new ArrayList<>();
        studentList.traverse(s -> {
            if (s.getName().equalsIgnoreCase(name)) result.add(s);
        });
        return result;
    }

    // Get all students (for sorting, analytics, etc.)
    public List<Student> getAllStudents() {
        List<Student> result = new ArrayList<>();
        studentList.traverse(result::add);
        return result;
    }

    // Undo last operation
    public boolean undo() {
        if (undoStack.isEmpty()) return false;
        OperationStack.Operation op = undoStack.pop();
        switch (op.type) {
            case ADD:
                deleteStudent(op.studentAfter.getId());
                break;
            case DELETE:
                addStudent(op.studentBefore);
                break;
            case UPDATE:
                updateStudent(op.studentBefore.getId(), op.studentBefore.getMarks(), op.studentBefore.getGpa());
                break;
        }
        saveToFile();
        return true;
    }

    // File persistence methods
    private void saveToFile() {
        FilePersistence.save(getAllStudents());
    }

    private void loadFromFile() {
        List<Student> loaded = FilePersistence.load();
        for (Student s : loaded) {
            studentList.add(s);
            studentMap.put(s.getId(), s);
            studentBST.insert(s);
            studentHeap.insert(s);
        }
    }
}

