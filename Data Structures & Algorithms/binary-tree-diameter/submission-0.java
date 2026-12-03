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
    public int diameterOfBinaryTree(TreeNode root) {
        if(root == null){
            return 0;
        }
        int leftdiem = diameterOfBinaryTree(root.left);
        int rightdiem = diameterOfBinaryTree(root.right);
        int currdiem = hight(root.left)+hight(root.right);
        return Math.max(Math.max(leftdiem,rightdiem),currdiem);
    }
    private int hight(TreeNode root){
        if(root== null){
            return 0;
        }
        int left = hight(root.left);
        int right = hight(root.right);
        return 1+Math.max(left,right);
    }
}
