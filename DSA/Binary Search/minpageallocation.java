// Problem: Minimize the maximum pages assigned when allocating books.

class Solution {

    public int findPages(int[] arr, int n, int m) {

        // More students than books
        if (m > n) {
            return -1;
        }

        int low = 0;
        int high = 0;

        // Find max book pages and total pages
        for (int pages : arr) {
            low = Math.max(low, pages);
            high += pages;
        }

        int ans = -1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (canAllocate(arr, m, mid)) {
                ans = mid;
                high = mid - 1; // try smaller answer
            } else {
                low = mid + 1; // need larger answer
            }
        }

        return ans;
    }

    private boolean canAllocate(int[] arr, int students, int maxPages) {

        int studentCount = 1;
        int currentPages = 0;

        for (int pages : arr) {

            if (currentPages + pages <= maxPages) {
                currentPages += pages;
            } else {
                studentCount++;
                currentPages = pages;

                if (studentCount > students) {
                    return false;
                }
            }
        }

        return true;
    }
}   