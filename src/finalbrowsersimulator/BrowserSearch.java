/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package finalbrowsersimulator;

/**
 * Manual linear search through the pages stored in the browser stack.
 * Does not use Java Collections or built-in array search methods.
 */
public class BrowserSearch {

    public int linearSearch(BrowserHistoryStack stack, String keyword) {
        if (stack == null || keyword == null) {
            return -1;
        }

        String key = keyword.trim();
        if (key.length() == 0) {
            return -1;
        }

        for (int i = 0; i < stack.size(); i++) {
            String page = stack.get(i);
            if (page != null && containsIgnoreCase(page, key)) {
                return i;
            }
        }
        return -1;
    }

    private boolean containsIgnoreCase(String text, String keyword) {
        String haystack = text.toLowerCase();
        String needle = keyword.toLowerCase();
        int n = haystack.length();
        int m = needle.length();

        if (m == 0) {
            return true;
        }
        if (m > n) {
            return false;
        }

        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && haystack.charAt(i + j) == needle.charAt(j)) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }
        return false;
    }
}
