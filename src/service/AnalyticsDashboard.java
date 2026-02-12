package service;

import model.Student;
import java.util.Collections;
import java.util.List;

public class AnalyticsDashboard {
    public static double average(List<Student> students) {
        if (students.isEmpty()) return 0;
        double sum = 0;
        for (Student s : students) sum += s.getMarks();
        return sum / students.size();
    }

    public static double median(List<Student> students) {
        if (students.isEmpty()) return 0;
        List<Double> marks = new java.util.ArrayList<>();
        for (Student s : students) marks.add(s.getMarks());
        Collections.sort(marks);
        int n = marks.size();
        if (n % 2 == 1) return marks.get(n/2);
        return (marks.get(n/2 - 1) + marks.get(n/2)) / 2.0;
    }

    public static double highest(List<Student> students) {
        double max = Double.NEGATIVE_INFINITY;
        for (Student s : students) max = Math.max(max, s.getMarks());
        return max == Double.NEGATIVE_INFINITY ? 0 : max;
    }

    public static double lowest(List<Student> students) {
        double min = Double.POSITIVE_INFINITY;
        for (Student s : students) min = Math.min(min, s.getMarks());
        return min == Double.POSITIVE_INFINITY ? 0 : min;
    }

    public static double passPercentage(List<Student> students, double passMark) {
        if (students.isEmpty()) return 0;
        int pass = 0;
        for (Student s : students) if (s.getMarks() >= passMark) pass++;
        return 100.0 * pass / students.size();
    }
}
