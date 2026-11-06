// Problem: Search a sorted array recursively using binary search.

public class binaryearch {

    int run(int[] a, int low, int high, int t) {

        if (low > high) {
            return -1;
        }

        int mid = (low + high) / 2;

        if (a[mid] == t) {
            return mid;
        }

        if (a[mid] < t) {
            return run(a, mid + 1, high, t);
        }

        return run(a, low, mid - 1, t);
    }

    public static void main(String[] args) {

        int[] a = {10, 20, 30, 40, 50, 60};

        binaryearch b = new binaryearch();

        int result = b.run(a, 0, a.length - 1, 40);

        System.out.println(result);
    }
}