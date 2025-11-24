import java.util.ArrayList;

public class SortedList {
    private ArrayList<String> data;

    public SortedList() {
        data = new ArrayList<>();
    }

    // Public method to insert a String using binary search to determine insertion point
    public void add(String value) {
        int index = binarySearchInsert(value);
        data.add(index, value);
    }

    // Returns index if found, otherwise -(insertionPoint) - 1 (like Java's binarySearch)
    public int search(String value) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareTo(data.get(mid));

            if (cmp == 0)
                return mid;
            else if (cmp < 0)
                high = mid - 1;
            else
                low = mid + 1;
        }

        // not found → return negative insertion point - 1
        return -(low + 1);
    }

    // Determine insertion point using binary search
    private int binarySearchInsert(String value) {
        int low = 0;
        int high = data.size() - 1;

        while (low <= high) {
            int mid = (low + high) / 2;
            int cmp = value.compareTo(data.get(mid));

            if (cmp == 0) {
                return mid; // duplicate insertion allowed at same position
            } else if (cmp < 0) {
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        return low;  // insertion point
    }

    public ArrayList<String> getAll() {
        return data;
    }

    @Override
    public String toString() {
        return data.toString();
    }
}
