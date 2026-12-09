package finalbrowsersimulator;

/**
 * Manually sorts a copy of the browser history using Insertion Sort.
 */
public class BrowserSort {

    public String[] insertionSort(BrowserHistoryStack stack) {
        if (stack == null) {
            return new String[0];
        }

        String[] pages = copyToArray(stack);

        for (int i = 1; i < pages.length; i++) {
            String currentPage = pages[i];
            int j = i - 1;

            while (j >= 0 && compare(pages[j], currentPage) > 0) {
                pages[j + 1] = pages[j];
                j--;
            }
            pages[j + 1] = currentPage;
        }

        return pages;
    }

    public String[] sortInPlace(BrowserHistoryStack stack) {
        String[] sortedPages = insertionSort(stack);
        if (stack != null) {
            for (int i = 0; i < sortedPages.length; i++) {
                stack.set(i, sortedPages[i]);
            }
        }
        return sortedPages;
    }

    private String[] copyToArray(BrowserHistoryStack stack) {
        String[] pages = new String[stack.size()];
        for (int i = 0; i < pages.length; i++) {
            pages[i] = stack.get(i);
        }
        return pages;
    }

    private int compare(String a, String b) {
        String first = a.toLowerCase();
        String second = b.toLowerCase();
        int length = first.length();
        if (second.length() < length) {
            length = second.length();
        }
        for (int i = 0; i < length; i++) {
            if (first.charAt(i) < second.charAt(i)) {
                return -1;
            }
            if (first.charAt(i) > second.charAt(i)) {
                return 1;
            }
        }
        if (first.length() < second.length()) {
            return -1;
        }
        if (first.length() > second.length()) {
            return 1;
        }
        return 0;
    }
}
