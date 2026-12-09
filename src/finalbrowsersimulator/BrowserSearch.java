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
