// Java program to find the smallest range
import java.util.*;

class GfG{
    static ArrayList<Integer> findSmallestRange(int[][] arr) {
        int k = arr.length;
        int n = arr[0].length;

        // Pointers for each of the k rows
        int[] ptr = new int[k];

        int minRange = Integer.MAX_VALUE;
        int start = -1, end = -1;

        while (true) {
            int minVal = Integer.MAX_VALUE;
            int maxVal = Integer.MIN_VALUE;
            int minRow = -1;

            // Traverse all k rows to get current min and max
            for (int i = 0; i < k; i++) {
                // If any list is exhausted, stop the loop
                if (ptr[i] == n) {
                    ArrayList<Integer> result = new ArrayList<>();
                    result.add(start);
                    result.add(end);
                    return result;
                }

                // Track min value and its row index
                if (arr[i][ptr[i]] < minVal) {
                    minVal = arr[i][ptr[i]];
                    minRow = i;
                }

                // Track current max value
                if (arr[i][ptr[i]] > maxVal) {
                    maxVal = arr[i][ptr[i]];
                }
            }

            // Update the result range if a smaller range is found
            if (maxVal - minVal < minRange) {
                minRange = maxVal - minVal;
                start = minVal;
                end = maxVal;
            }

            // Move the pointer of the row with minimum value
            ptr[minRow]++;
        }
    }

    public static void main(String[] args) {
        int[][] arr = {
            {4, 7, 9, 12, 15},
            {0, 8, 10, 14, 20},
            {6, 12, 16, 30, 50}
        };

        ArrayList<Integer> res = findSmallestRange(arr);

        System.out.println(res.get(0) + " " + res.get(1));
    }
}
