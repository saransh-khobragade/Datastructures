package pattern.tree;

import syntax.TreeNode;
import syntax.Trees;

public class BinaryTreeMaximumPathSum {
    static  int max = Integer.MIN_VALUE;

    public static void main(String[] args) {
        Integer[] arr = new Integer[]{-10,9,20,null,null,15,7};
        TreeNode root = Trees.build(arr);
        System.out.println(maxPathSum(root));
    }

    public static int maxPathSum(TreeNode root) {
        maxPathSumUtil(root);
        return max;
    }

    public static int maxPathSumUtil(TreeNode root) {
        if(root == null){
            return 0;
        }
        int leftMax = Math.max(0,maxPathSumUtil(root.left));
        int rightMax = Math.max(0,maxPathSumUtil(root.right));

        max = Math.max(max, root.val + leftMax + rightMax);

        return root.val + Math.max(leftMax , rightMax);
    }
}
