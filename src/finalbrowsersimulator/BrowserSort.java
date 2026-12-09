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

    private String[] copyToArray(BrowserHistoryStack stack) {
        String[] pages = new String[stack.size()];
        for (int i = 0; i < pages.length; i++) {
            pages[i] = stack.get(i);
        }
        return pages;
