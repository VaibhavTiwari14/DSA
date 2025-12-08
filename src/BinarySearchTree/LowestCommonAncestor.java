package BinarySearchTree;

import BinaryTree.TreeNode;

public class LowestCommonAncestor {
    public static TreeNode find(TreeNode root, TreeNode p, TreeNode q){
        if(root == null) return null;
        int curr = root.val;
        if(p.val < curr && q.val < curr) return find(root.left, p, q);
        else if(p.val > curr && q.val > curr) return find(root.right, p, q);
        return root;
    }
}
