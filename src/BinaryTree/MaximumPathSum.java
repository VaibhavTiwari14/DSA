package BinaryTree;

public class MaximumPathSum {
    private static int find(TreeNode root, int[] ans){
        if(root == null) return 0;
        int leftMax = Math.max(0, find(root.left, ans));
        int rightMax = Math.max(0, find(root.right, ans));
        ans[0] = Math.max(ans[0], root.val + leftMax + rightMax);
        return root.val + Math.max(leftMax, rightMax);
    }
}
