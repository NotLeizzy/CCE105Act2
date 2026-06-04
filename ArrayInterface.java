package CCE105Act1;

public interface ArrayInterface {
    boolean insert(String name);
    boolean isFull();
    boolean isEmpty();
    int getCount();
    boolean search(String name);
    boolean update(String oldName, String newName);
    boolean delete(String name);
    boolean display();
}
