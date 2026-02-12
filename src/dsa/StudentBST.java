package dsa;

import model.Student;

public class StudentBST {
    private class Node {
        Student data;
        Node left, right;
        Node(Student data) {
            this.data = data;
        }
    }

    private Node root;
    private int size;

    public void insert(Student student) {
        root = insertRec(root, student);
        size++;
    }

    private Node insertRec(Node root, Student student) {
        if (root == null) return new Node(student);
        if (student.getMarks() < root.data.getMarks()) {
            root.left = insertRec(root.left, student);
        } else {
            root.right = insertRec(root.right, student);
        }
        return root;
    }

    public Student findTopper() {
        if (root == null) return null;
        Node current = root;
        while (current.right != null) {
            current = current.right;
        }
        return current.data;
    }

    public void inOrder(java.util.function.Consumer<Student> action) {
        inOrderRec(root, action);
    }

    private void inOrderRec(Node node, java.util.function.Consumer<Student> action) {
        if (node != null) {
            inOrderRec(node.left, action);
            action.accept(node.data);
            inOrderRec(node.right, action);
        }
    }

    public int size() {
        return size;
    }
}
