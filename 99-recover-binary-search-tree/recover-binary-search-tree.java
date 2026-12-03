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
    int i=0;
    public void recoverTree(TreeNode root) {
        List<Integer> li =new ArrayList<>();
        help1(root,li);
        Collections.sort(li);
        i=0;
        help2(li,root);

    }
    public void help1(TreeNode root, List<Integer> li){
        if(root==null) return;
        help1(root.left,li);
        li.add(root.val);
        help1(root.right,li);
    }
    
    public void help2(List<Integer> li,TreeNode root){
        if(root==null) return;
        
        help2(li,root.left);
        root.val =li.get(i);
        i++;
        help2(li,root.right);
    }
}