package CCE105Act1;

public class Array implements ArrayInterface {
    private String[] elements;
    private int size = 0;

    public Array() {
        this(10);
    }

    public Array(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Capacity must be greater than 0.");
        }

        elements = new String[capacity];
    }

    // Algorithm:
    // 1. Check if the array is full.
    // 2. If full, return false.
    // 3. If not full, insert the new value into the next available position.
    // 4. Increase the element count by 1.
    public boolean insert(String name) {
        if (isFull()) {
            return false;
        }

        elements[size] = name;
        size++;
        return true;
    }

    // Algorithm:
    // 1. Compare the current element count with the array capacity.
    // 2. Return true if size is equal to capacity; otherwise, return false.
    public boolean isFull() {
        return size >= elements.length;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public int getCount() {
        return size;
       
    }

    @Override
    public boolean search(String name) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(name)) {
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean update(String oldName, String newName) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(oldName)) {
                elements[i] = newName;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean delete(String name) {
        for (int i = 0; i < size; i++) {
            if (elements[i].equals(name)) {
                // Shift elements to the left
                for (int j = i; j < size - 1; j++) {
                    elements[j] = elements[j + 1];
                }
                size--;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean display() {
        if (isEmpty()) {
            System.out.println("No members registered.");
            return false;
        }

        System.out.println("Current Members:");
        for (int i = 0; i < size; i++) {
            System.out.println((i + 1) + ". " + elements[i]);
        }
        return true;
    }
}
