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
