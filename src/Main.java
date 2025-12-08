import BinaryTree.BuildBinaryTree;
import BinaryTree.TreeNode;
import BinaryTree.ViewsInBinaryTree;

public class Main {
    public static void main(String[] args) {
        int[] arr = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};

        TreeNode root = BuildBinaryTree.build(arr);
        BuildBinaryTree.printPretty(root);
        System.out.println(ViewsInBinaryTree.topView(root));
        System.out.println(ViewsInBinaryTree.leftView(root));
    }
}
