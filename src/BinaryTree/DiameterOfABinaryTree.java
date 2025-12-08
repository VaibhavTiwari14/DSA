package BinaryTree;

public class DiameterOfABinaryTree {
    public static int find(TreeNode root, int[] ans){
        if(root == null) return 0;
        int leftMax = find(root.left,ans);
        int rightMax = find(root.right, ans);
        ans[0] = Math.max(leftMax + rightMax, ans[0]);
        return Math.max(leftMax, rightMax) + 1;
    }
}
