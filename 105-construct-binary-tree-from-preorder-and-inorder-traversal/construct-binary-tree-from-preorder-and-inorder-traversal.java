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
    int idx=0;
    Map<Integer,Integer> mp;
    public TreeNode buildTree(int[] preorder, int[] inorder) {
        mp = new HashMap<>();
        idx=0;
        for(int i=0;i<inorder.length;i++){
            mp.put(inorder[i],i);
        }
        return help(preorder,0,preorder.length-1);
    }

    public TreeNode help(int[] arr,int i,int j){
        if(i>j) return null;
        int rootval = arr[idx++];
        TreeNode root = new TreeNode(rootval);
        
        int mid = mp.get(rootval);

        root.left = help(arr,i,mid-1);
        root.right = help(arr,mid+1,j);

        return root;
    }
}