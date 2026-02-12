package dsa;

import model.Student;

public class StudentMaxHeap {
    private Student[] heap;
    private int size;
    private int capacity;

    public StudentMaxHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new Student[capacity + 1]; // 1-based indexing
        this.size = 0;
    }

    public void insert(Student student) {
        if (size >= capacity) throw new IllegalStateException("Heap full");
        heap[++size] = student;
        swim(size);
    }

    public Student extractMax() {
        if (size == 0) return null;
        Student max = heap[1];
        heap[1] = heap[size--];
        sink(1);
        return max;
    }

    private void swim(int k) {
        while (k > 1 && heap[k].getMarks() > heap[k/2].getMarks()) {
            Student temp = heap[k];
            heap[k] = heap[k/2];
            heap[k/2] = temp;
            k = k/2;
        }
    }

    private void sink(int k) {
        while (2*k <= size) {
            int j = 2*k;
            if (j < size && heap[j].getMarks() < heap[j+1].getMarks()) j++;
            if (heap[k].getMarks() >= heap[j].getMarks()) break;
            Student temp = heap[k];
            heap[k] = heap[j];
            heap[j] = temp;
            k = j;
        }
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public Student peek() {
        return size == 0 ? null : heap[1];
    }
}
