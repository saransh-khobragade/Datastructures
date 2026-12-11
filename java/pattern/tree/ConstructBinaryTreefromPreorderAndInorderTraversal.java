package pattern.tree;

import syntax.TreeNode;

import java.util.HashMap;
import java.util.Map;

public class ConstructBinaryTreefromPreorderAndInorderTraversal {
    static int firstValue = 0;
    static Map<Integer, Integer> hmap = new HashMap<>();

    public static void main(String[] args) {
        int[] preorder = new int[]{-1};
        int[] inorder = new int[]{-1};

        System.out.println(buildTree(preorder, inorder).val);
    }

    public static TreeNode buildTree(int[] preorder, int[] inorder) {
        firstValue = 0;
        hmap.clear();

        for (int i = 0; i < inorder.length; i++) {
            hmap.put(inorder[i], i);
        }
        return build(preorder,0,inorder.length-1);
    }
    public static TreeNode build(int[] preorder,int left, int right){
        if(left > right){
            return null;
        }
        TreeNode root = new TreeNode(preorder[firstValue++],null,null);
        int mid = hmap.get(root.val);
        root.left = build(preorder,left,mid-1);
        root.right = build(preorder,mid+1,right);
        return root;
    }
}
