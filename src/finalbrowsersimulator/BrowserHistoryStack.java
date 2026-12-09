package finalbrowsersimulator;

/**
 * Manually implemented array-based stack for browser navigation.
 * Last webpage visited is always on top (LIFO: Last In, First Out).
 * Index 0 is the bottom of the stack. The highest index is the top.
 */
public class BrowserHistoryStack {

    private String[] pages;
    private int top;
    private int capacity;

    public BrowserHistoryStack(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Capacity cannot be negative.");
        }
        this.capacity = capacity;
        this.pages = new String[capacity];
        this.top = -1;
    }

    // PUSH: store a page on top. Returns false when the stack is already full.
    public boolean push(String url) {
        if (isFull()) {
            return false;
        }
        top++;
        pages[top] = url;
        return true;
    }

    // POP: remove the top page and return it. Returns null when the stack is empty.
    public String pop() {
        if (isEmpty()) {
            return null;
        }
        String url = pages[top];
        pages[top] = null;
        top--;
        return url;
    }

    public String peek() {
        if (isEmpty()) {
            return null;
        }
        return pages[top];
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public int size() {
        return top + 1;
    }

    public String get(int index) {
        if (index < 0 || index > top) {
            return null;
        }
        return pages[index];
    }

    void set(int index, String url) {
        if (index < 0 || index > top) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        pages[index] = url;
    }

    public int capacity() {
        return capacity;
    }
}
