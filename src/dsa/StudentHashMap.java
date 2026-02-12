package dsa;

import model.Student;

public class StudentHashMap {
    private static class Entry {
        String key;
        Student value;
        Entry next;
        Entry(String key, Student value) {
            this.key = key;
            this.value = value;
        }
    }

    private Entry[] table;
    private int capacity;
    private int size;
    private static final double LOAD_FACTOR = 0.75;

    public StudentHashMap() {
        this.capacity = 16;
        this.table = new Entry[capacity];
        this.size = 0;
    }

    private int hash(String key) {
        return Math.abs(key.hashCode()) % capacity;
    }

    public void put(String key, Student value) {
        int index = hash(key);
        Entry head = table[index];
        Entry current = head;
        while (current != null) {
            if (current.key.equals(key)) {
                current.value = value;
                return;
            }
            current = current.next;
        }
        Entry newEntry = new Entry(key, value);
        newEntry.next = head;
        table[index] = newEntry;
        size++;
        if ((double)size / capacity > LOAD_FACTOR) {
            resize();
        }
    }

    public Student get(String key) {
        int index = hash(key);
        Entry current = table[index];
        while (current != null) {
            if (current.key.equals(key)) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public boolean remove(String key) {
        int index = hash(key);
        Entry current = table[index];
        Entry prev = null;
        while (current != null) {
            if (current.key.equals(key)) {
                if (prev == null) {
                    table[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return true;
            }
            prev = current;
            current = current.next;
        }
        return false;
    }

    private void resize() {
        int newCapacity = capacity * 2;
        Entry[] newTable = new Entry[newCapacity];
        for (int i = 0; i < capacity; i++) {
            Entry current = table[i];
            while (current != null) {
                Entry next = current.next;
                int index = Math.abs(current.key.hashCode()) % newCapacity;
                current.next = newTable[index];
                newTable[index] = current;
                current = next;
            }
        }
        table = newTable;
        capacity = newCapacity;
    }

    public int size() {
        return size;
    }
}
