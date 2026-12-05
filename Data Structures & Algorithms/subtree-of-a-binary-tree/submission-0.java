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
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        if(root == null || subRoot == null){
            return root == subRoot;
        }

        if(root.val == subRoot.val && isSameval(root,subRoot)){
            return true;
        }
        return isSubtree(root.left,subRoot) || isSubtree(root.right,subRoot);
    }
    private boolean isSameval(TreeNode root , TreeNode subRoot){
        if(root == null || subRoot == null){
            return root == subRoot;
        }
        boolean isleftSame = isSameval(root.left,subRoot.left);
        boolean isrightSame = isSameval(root.right,subRoot.right);

        return isleftSame && isrightSame && root.val == subRoot.val;
    }
}