package Binary_Search;

class InfiniteArray {
    private int[] arr;

    InfiniteArray(int[] arr) {
        this.arr = arr;
    }

    public int get(int index) {
        if (index >= arr.length) {
            return Integer.MAX_VALUE;
        }
        return arr[index];
    }
}

public class Unbounded_Search {

    public int unboundedSearch(InfiniteArray arr, int target) {

        // Check the first element
        if (arr.get(0) == target) {
            return 0;
        }

        if (arr.get(0) > target) {
            return -1;
        }

        // Find the search range
        int i = 1;

        while (arr.get(i) < target) {
            i = i * 2;
        }

        int s = i / 2;
        int e = i;

        // Apply normal binary search
        while (s <= e) {

            int mid = s + (e - s) / 2;

            if (arr.get(mid) == target) {
                return mid;
            }

            if (arr.get(mid) > target) {
                e = mid - 1;
            } else {
                s = mid + 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {

        int[] data = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};

        InfiniteArray arr = new InfiniteArray(data);

        Unbounded_Search obj = new Unbounded_Search();

        int target = 4;

        System.out.println(obj.unboundedSearch(arr, target));
    }
}