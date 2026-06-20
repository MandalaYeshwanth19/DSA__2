import java.util.*;

class IndexEntry {
    long logicalOffset;
    long physicalPosition;

    IndexEntry(long logicalOffset, long physicalPosition) {
        this.logicalOffset = logicalOffset;
        this.physicalPosition = physicalPosition;
    }
}

public class KafkaSparseIndex {

    // Binary Search on Sparse Index
    static int binarySearch(IndexEntry[] index, long targetOffset) {
        int low = 0;
        int high = index.length - 1;
        int result = -1;

        while (low <= high) {
            int mid = (low + high) / 2;

            if (index[mid].logicalOffset <= targetOffset) {
                result = mid;
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Sample Sparse Offset Index
        IndexEntry[] index = {
                new IndexEntry(0, 0),
                new IndexEntry(100, 4096),
                new IndexEntry(200, 8192),
                new IndexEntry(300, 12288),
                new IndexEntry(400, 16384),
                new IndexEntry(500, 20480)
        };

        long targetOffset = 275;

        int pos = binarySearch(index, targetOffset);

        if (pos == -1) {
            System.out.println("Offset not found.");
            return;
        }

        System.out.println("Target Offset : " + targetOffset);
        System.out.println("Nearest Index Entry");
        System.out.println("Logical Offset : " + index[pos].logicalOffset);
        System.out.println("Physical Position : " + index[pos].physicalPosition);

        System.out.println("\nSequential Scan:");
        for (long offset = index[pos].logicalOffset; offset <= targetOffset; offset++) {
            System.out.println("Scanning Record Offset : " + offset);
        }

        System.out.println("\nRecord Found at Offset " + targetOffset);
    }
}