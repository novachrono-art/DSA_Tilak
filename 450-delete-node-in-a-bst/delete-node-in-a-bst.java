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
    public TreeNode deleteNode(TreeNode root, int key) {
        return help(root,key);
    }
    public TreeNode help(TreeNode root, int key){
        if(root==null) return null;
        if(root.val<key){
            root.right= help(root.right,key);
        }
        else if(root.val>key){
            root.left =  help(root.left,key);
        }
        else{
            if(root.left==null){
                return root.right;
            }
            if(root.right==null){
                return root.left;
            }
            root.val  =min(root.right);
            root.right =  help(root.right,root.val);
        }
        return root;
    }

    public int min(TreeNode root){
        int val = root.val;
        while(root.left!=null){
            val = root.left.val;
            root=root.left;
        }
        return val;
    }
}