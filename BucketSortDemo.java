import java.util.*;

public class BucketSortDemo {

    // Bucket Sort Function
    static int[] bucketSort(int[] arr, int maxVal, int k) {

        @SuppressWarnings("unchecked")
        List<Integer>[] buckets = new ArrayList[k];

        for (int i = 0; i < k; i++)
            buckets[i] = new ArrayList<>();

        int bucketWidth = (maxVal + k - 1) / k;

        // Step 1: Distribute elements into buckets
        for (int value : arr) {
            int bucketIndex = value / bucketWidth;
            if (bucketIndex >= k)
                bucketIndex = k - 1;
            buckets[bucketIndex].add(value);
        }

        // Step 2: Sort each bucket
        int[] out = new int[arr.length];
        int idx = 0;

        for (List<Integer> bucket : buckets) {
            Collections.sort(bucket);

            for (int value : bucket)
                out[idx++] = value;
        }

        return out;
    }

    public static void main(String[] args) {

        int[] durations = {37, 12, 78, 25, 91, 4, 56, 8, 33, 67, 19, 45};

        System.out.println("Original Array:");
        System.out.println(Arrays.toString(durations));

        int[] sorted = bucketSort(durations, 100, 10);

        System.out.println("\nSorted Array:");
        System.out.println(Arrays.toString(sorted));
    }
}