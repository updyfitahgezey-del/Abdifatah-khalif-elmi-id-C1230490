
import java.util.Arrays;
import java.util.EmptyStackException;

public class StringStack {
    private static final int INIT_SIZE = 2;
    private int pointer;
    private String[] elements;

    public StringStack() {
        this(INIT_SIZE);
    }

    public StringStack(int capacity) {
        pointer = 0;
        elements = new String[capacity];
    }


    public int count() {
        return pointer;
    }

    // Push a string
    public void add(String value) {
        if (count() == elements.length)
            enlarge();
        elements[pointer++] = value;
    }

    // remove a string
    public String remove() {
        if (isEmpty())
            throw new EmptyStackException();
        String val = elements[--pointer];
        elements[pointer] = null;
        return val;
    }

    // Peek at top element
    public String top() {
        if (isEmpty())
            throw new EmptyStackException();
        return elements[pointer - 1];
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return pointer == 0;
    }

    // Double the array size
    private void enlarge() {
        elements = Arrays.copyOf(elements, elements.length * 2);
    }

    // Display elements
    public void show() {
        if (isEmpty())
            throw new EmptyStackException();
        System.out.println("Current elements in stack:");
        for (int i = 0; i < pointer; i++)
            System.out.println(elements[i] + " ");
        System.out.println();
    }
}
