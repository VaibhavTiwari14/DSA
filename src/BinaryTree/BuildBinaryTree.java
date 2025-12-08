package BinaryTree;

public class BuildBinaryTree {
    static int idx = 0;

    public static TreeNode build(int[] arr) {
        idx = 0;  // reset index
        return ldr(arr);
    }

    private static TreeNode ldr(int[] arr) {
        if (idx >= arr.length) return null;

        int val = arr[idx++];
        if (val == -1) return null;

        TreeNode root = new TreeNode(val);
        root.left = ldr(arr);
        root.right = ldr(arr);

        return root;
    }

    public static void printPretty(TreeNode root) {
        printTree(root, "", true);
    }

    private static void printTree(TreeNode node, String prefix, boolean isTail) {
        if (node == null) return;

        System.out.println(prefix + (isTail ? "└── " : "├── ") + node.val);

        // If both children exist
        if (node.left != null || node.right != null) {
            if (node.left != null) {
                printTree(node.left, prefix + (isTail ? "    " : "│   "), node.right == null);
            }
            if (node.right != null) {
                printTree(node.right, prefix + (isTail ? "    " : "│   "), true);
            }
        }
    }

}
