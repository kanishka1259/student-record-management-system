package dsa;

import model.Student;

public class OperationStack {
    public static class Operation {
        public enum Type { ADD, DELETE, UPDATE }
        public Type type;
        public Student studentBefore;
        public Student studentAfter;
        public Operation(Type type, Student before, Student after) {
            this.type = type;
            this.studentBefore = before;
            this.studentAfter = after;
        }
    }

    private static class Node {
        Operation data;
        Node next;
        Node(Operation data) {
            this.data = data;
        }
    }

    private Node top;
    private int size;

    public void push(Operation op) {
        Node node = new Node(op);
        node.next = top;
        top = node;
        size++;
    }

    public Operation pop() {
        if (top == null) return null;
        Operation op = top.data;
        top = top.next;
        size--;
        return op;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public int size() {
        return size;
    }
}
