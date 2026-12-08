/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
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
        }
        String url = pages[top];
        pages[top] = null;
        top--;
        return url;
    }

    // PEEK: read the top page without removing it. Returns null when the stack is empty.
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

    // Index 0 is the bottom. size() - 1 is the top. Returns null when index is outside 0..top.
    public String get(int index) {
        if (index < 0 || index > top) {
            return null;
        }
        return pages[index];
    }

    public int capacity() {
        return capacity;
    }
}
