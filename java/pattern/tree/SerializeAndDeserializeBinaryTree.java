package pattern.tree;

import syntax.TreeNode;
import syntax.Trees;

import java.util.LinkedList;
import java.util.Queue;

public class SerializeAndDeserializeBinaryTree {
    public static void main(String[] args) {
        Integer[] arr = new Integer[]{1, 2, 3, null, null, 4, 5};
        TreeNode root = Trees.build(arr);

//        String s = serialize(root);
        String s = "1,2,3,#,#,4,5,#,#,#,#,";
        deserialize(s);
    }

    public static String serialize(TreeNode root) {
        if(root == null) return "";

        Queue<TreeNode> queue = new LinkedList<>();
        String str = new String();

        queue.offer(root);

        while (queue.size() != 0) {
            TreeNode curr = queue.poll();

            if (curr != null) {
                str += curr.val;
                str += ',';
                queue.offer(curr.left);
                queue.offer(curr.right);
            } else {
                str += '#';
                str += ',';
            }
        }
        return str;
    }

    // Decodes your encoded data to tree. "1,2,3,#,#,4,5,#,#,#,#,";
    public static TreeNode deserialize(String data) {
        if(data == "") return null;

        String[] arr = data.split(",");
        Queue<TreeNode> queue = new LinkedList<>();

        int i = 0;
        TreeNode root = new TreeNode(Integer.parseInt(arr[i++]), null, null);
        queue.offer(root);

        while(queue.size()!=0){
            TreeNode curr = queue.poll();
            if(!arr[i].equals("#")){
                curr.left = new TreeNode(Integer.parseInt(arr[i]), null, null);
                queue.offer(curr.left);
            }else{
                curr.left = null;
            }
            i+=1;

            if(!arr[i].equals("#")){
                curr.right = new TreeNode(Integer.parseInt(arr[i]), null, null);
                queue.offer(curr.right);
            }else{
                curr.right = null;
            }
            i+=1;
        }
        return root;
    }

}
