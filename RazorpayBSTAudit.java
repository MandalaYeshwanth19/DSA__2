class Node {
    String id;
    Node left, right;

    Node(String id) {
        this.id = id;
        left = right = null;
    }
}

public class RazorpayBSTAudit {

    // Insert a transaction ID into BST
    static Node insert(Node root, String id) {
        if (root == null)
            return new Node(id);

        if (id.compareTo(root.id) < 0)
            root.left = insert(root.left, id);
        else if (id.compareTo(root.id) > 0)
            root.right = insert(root.right, id);

        return root;
    }

    // Find height of BST
    static int height(Node root) {
        if (root == null)
            return 0;

        int leftHeight = height(root.left);
        int rightHeight = height(root.right);

        return Math.max(leftHeight, rightHeight) + 1;
    }

    public static void main(String[] args) {

        String[] ids = {
            "pay_NK7HxQ9zP3",
            "pay_AK8LmQ1xT5",
            "pay_ZX9BcD2eF4",
            "pay_GH7RtY8uI1",
            "pay_MN5OpQ3wE6",
            "pay_BV2XcL9kJ8",
            "pay_RT4YuI6oP0",
            "pay_QW1ErT5yU7",
            "pay_PL8MnB2vC3",
            "pay_DF6GhJ4kL9"
        };

        Node root = null;

        // Insert IDs into BST
        for (String id : ids) {
            root = insert(root, id);
        }

        int actualHeight = height(root);

        int n = ids.length;
        double expectedHeight = 1.39 * (Math.log(n) / Math.log(2));

        System.out.println("Number of Transaction IDs : " + n);
        System.out.printf("Expected BST Height       : %.2f%n", expectedHeight);
        System.out.println("Actual BST Height         : " + actualHeight);

        if (actualHeight > expectedHeight + 2) {
            System.out.println("BST appears unbalanced.");
            System.out.println("Possible causes:");
            System.out.println("1. Timestamp/sequential prefixes in IDs.");
            System.out.println("2. Non-uniform ID generation or insertion order.");
        } else {
            System.out.println("BST height is within the expected range.");
        }
    }
}