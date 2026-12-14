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
    public boolean isSameTree(TreeNode p, TreeNode q) {
        
        // base case : if both trees are null , they are identical 
        if(p==null && q == null){

            return true;

        }

        // if only one tree is null or the values are different they are not identical

        if(p == null || q == null || p.val !=q.val ){
            return false ;

        }

        // recursively check if the left and rigth subtree  are identical 

        return isSameTree(p.left,q.left) && isSameTree(p.right , q.right );
        

    }
}