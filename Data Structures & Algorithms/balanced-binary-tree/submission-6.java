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
    public boolean isBalanced(TreeNode root) {
        if(balanced(root) == -1) return false;
        else return true;        
    }

    public int balanced(TreeNode root){
        if(root==null) return 0;

        int leftH = balanced(root.left);
        if(leftH == -1) return -1;

        int rightH = balanced(root.right);
        if(rightH == -1) return -1;

        if(Math.abs(leftH-rightH)>1) return -1;

        return 1 + Math.max(leftH,rightH);
    }
}
//n- no of nodes
//h - height of tree
//   										1
//                                 2                  3
//                            4                           5
//                        6                                   7
// Reasons why this line is mandatory 
// int leftH = balanced(root.left);
//         //if(leftH == -1) return -1;  --- this

//         int rightH = balanced(root.right);
//         //if(rightH == -1) return -1;   ----this

// 1.In this case both 2 and 3 return -1 , hence this becomes 0
// if(Math.abs(leftH-rightH)>1) return -1;
// and final return is 1+Math.max(-1,-1) =0
// which makes the result true, but expected is false

// 2. At any node if it gets -1(example left node, then it doesnt try for the right node, immediately returns -1 to the main method.

