package pattern.tree;

import syntax.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreefromPreorderandInorderTraversal {

    static int index = 0;
    static Map<Integer, Integer> inOrderMap = new HashMap<>();

    public static void main(String[] args) {
        int[] preorder = {3, 9, 20, 15, 7};
        int[] inorder = {9, 3, 15, 20, 7};

        System.out.println(buildTree(preorder, inorder));
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        for (int i = 0; i < inorder.length; i++) {
            inOrderMap.put(inorder[i], i);
        }
        return build(preorder, 0, inorder.length - 1);
    }

    public static TreeNode build(int[] preorder, int left, int right) {
        if (left >= right) {
            return null;
        } else {
            TreeNode root = new TreeNode(preorder[index++], null, null);

            int mid = inOrderMap.get(root.val);

            root.left = build(preorder, left, mid - 1);
            root.right = build(preorder, mid+1, right);
            return root;
        }
    }
}
