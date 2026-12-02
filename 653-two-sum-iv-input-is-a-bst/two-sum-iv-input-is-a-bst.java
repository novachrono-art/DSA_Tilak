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
    public boolean findTarget(TreeNode root, int k) {
        List<Integer> ans =new ArrayList<>();
        help(root,ans);
        int i=0;
        int j=ans.size()-1;
        while(i<j){
            int x=ans.get(i);
            int y=ans.get(j);
            if(x+y==k){
                return true;
            }
            else if(x+y>k){
                j--;
            }
            else{
                i++;
            }
        }
        return false;
    }
    public void help(TreeNode root,List<Integer> li){
        if(root==null) return;
        help(root.left,li);
        li.add(root.val);
        help(root.right,li);
    }
}