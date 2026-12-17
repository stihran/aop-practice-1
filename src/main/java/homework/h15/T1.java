package homework.h15;

import javax.swing.tree.TreeNode;

// base
// https://leetcode.com/problems/invert-binary-tree/
public class T1 {
  public static class TreeNode {
    int val;
    TreeNode left;
    TreeNode right;

    TreeNode() {}

    TreeNode(int val) {
      this.val = val;
    }

    TreeNode(int val, TreeNode left, TreeNode right) {
      this.val = val;
      this.left = left;
      this.right = right;
    }
  }

  class Solution {
    public TreeNode invertTree(TreeNode root) {
      if (root == null) return null;
      TreeNode tmp = root.left;
      root.left = invertTree(root.right);
      root.right = invertTree(tmp);
      return root;
    }
  }
}
