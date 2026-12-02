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
    TreeNode pre;
    TreeNode f;
    TreeNode m;
    TreeNode la;
    public void recoverTree(TreeNode root) {
        pre=null;
        f=null;
        m=null;
        la=null;
        help(root);
        if(f!=null && la!=null){
            int tmp =f.val;
            f.val=la.val;
            la.val=tmp;
        }
        else if(f!=null && m!=null){
             int tmp =f.val;
            f.val=m.val;
            m.val=tmp;
        }

    }

    public void help(TreeNode root){
        if(root==null) return;
        help(root.left);
        if(pre!=null && pre.val>root.val){
            if(f==null){
                f=pre;
                m=root;
            }
            else{
                la=root;
            }
        }
        pre=root;
        help(root.right);
    }
}