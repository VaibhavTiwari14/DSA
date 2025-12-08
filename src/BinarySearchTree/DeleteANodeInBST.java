package BinarySearchTree;

import BinaryTree.TreeNode;

public class DeleteANodeInBST {
    public static TreeNode delete(TreeNode root, int val){
        if(root == null) return null;

        if(root.val > val) root.left = delete(root.left,val);
        else if (root.val < val) root.right = delete(root.right,val);
        else{
            if(root.left == null && root.right == null) return null;
            else if (root.left == null) return root.right;
            else if (root.right == null) return root.left;
            else{
                TreeNode leftMax = findMaxInLeft(root.left);
                root.val = leftMax.val;
                root.left = delete(root.left,leftMax.val);
            }
        }
        return root;
    }

    private static TreeNode findMaxInLeft(TreeNode root) {
        TreeNode d = root;
        while (d.right != null){
            d = d.right;
        }
        return d;
    }
}
