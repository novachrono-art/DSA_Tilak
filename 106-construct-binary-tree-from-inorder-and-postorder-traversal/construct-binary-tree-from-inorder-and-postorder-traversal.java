/**
 * Definition for a binary tree node.
 * public class TreeNode {
 *     int val;
 *     TreeNode left;
 *     TreeNode right;
 *     TreeNode() {}
 *     TreeNode(int val) { this.val = val; }
 *     TreeNode(int val, TreeNode left, TreeNode right) {
 *         this.val = val;
 *         this.left = left;
 *         this.right = right;
 *     }
 * }
 */
class Solution {
    Map<Integer,Integer> in;
    int idx=0;
    public TreeNode buildTree(int[] inorder, int[] postorder) {
        in  = new HashMap<>();
        idx =postorder.length-1;
        for(int i=0;i<inorder.length;i++){
            in.put(inorder[i],i);
        }
        return help(postorder,0,postorder.length-1);
    }

    public TreeNode help(int[] post,int i,int j){
        if(i>j) return null;
        int rootval = post[idx];
        idx--;
        TreeNode root = new TreeNode(rootval);
        int mid  =in.get(rootval);

        root.right = help(post,mid+1,j);
        root.left = help(post,i,mid-1);

        return root;
    }
}