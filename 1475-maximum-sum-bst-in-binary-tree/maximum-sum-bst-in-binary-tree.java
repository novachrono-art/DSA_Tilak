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
    public int maxSumBST(TreeNode root) {
        return solve(root).ans;
    }
public Nod solve(TreeNode root){
        if(root==null){
            return new Nod(true,0,0,Integer.MIN_VALUE,Integer.MAX_VALUE);
        }
        Nod left = solve(root.left);
        Nod right =solve(root.right);
        if(left.bst && right.bst && left.max<root.val && right.min>root.val){
            int sum=left.sum+right.sum+root.val;
            int ans =Math.max(sum,Math.max(left.ans,right.ans));
            int min=Math.min(root.val,left.min);
            int max =Math.max(root.val,right.max);
            return new Nod(true,sum,ans,max,min);
        }
        
        return new Nod(false,0,Math.max(left.ans,right.ans),Integer.MAX_VALUE,Integer.MIN_VALUE);
    }
}
class Nod{
    boolean bst;
    int sum;
    int ans;
    int max;
    int min;
    
    Nod(boolean bst,int sum,int ans,int max,int min){
        this.bst=bst;
        this.sum=sum;
        this.ans=ans;
        this.max=max;
        this.min=min;
    }
}