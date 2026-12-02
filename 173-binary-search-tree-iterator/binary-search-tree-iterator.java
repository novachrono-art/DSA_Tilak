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
class BSTIterator {
    List<Integer> li;
    int idx=0;
    public BSTIterator(TreeNode root) {
        li = new ArrayList<>();
        idx=0;
        help(root); 
    }
    
    public int next() {
        int ans = li.get(idx);
        idx++;
        return ans;
    }
    
    public boolean hasNext() {
        return idx<li.size();
    }

    public void help(TreeNode root){
        if(root==null) return;
        help(root.left);
        li.add(root.val);
        help(root.right);
    }
}

/**
 * Your BSTIterator object will be instantiated and called as such:
 * BSTIterator obj = new BSTIterator(root);
 * int param_1 = obj.next();
 * boolean param_2 = obj.hasNext();
 */