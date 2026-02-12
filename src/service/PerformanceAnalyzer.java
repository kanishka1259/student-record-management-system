package service;

import model.Student;
import java.util.List;

public class PerformanceAnalyzer {
    public static <T> T measure(String operation, String complexity, RunnableWithResult<T> action) {
        long start = System.nanoTime();
        T result = action.run();
        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;
        System.out.printf("%s: %s\nExecution time: %.6f ms\n", operation, complexity, ms);
        return result;
    }

    public static void measure(String operation, String complexity, Runnable action) {
        long start = System.nanoTime();
        action.run();
        long end = System.nanoTime();
        double ms = (end - start) / 1_000_000.0;
        System.out.printf("%s: %s\nExecution time: %.6f ms\n", operation, complexity, ms);
    }

    public interface RunnableWithResult<T> {
        T run();
    }
}
