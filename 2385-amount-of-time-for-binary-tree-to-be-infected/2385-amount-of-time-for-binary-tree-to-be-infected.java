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
 class Pair {
  TreeNode node;
  int dist;

  public Pair(TreeNode node, int dist) {
    this.node = node;
    this.dist = dist;
  }
}
class Solution {
     static TreeNode start;
  static HashMap<TreeNode, TreeNode> parent;
    public int amountOfTime(TreeNode root, int target) {
        start = null;
    parent = new HashMap<>();
    dfs(root, target);
    Queue<Pair> q = new LinkedList<>();
    q.add(new Pair(start, 0));
    HashSet<TreeNode> brund = new HashSet<>();
    brund.add(start);
    int time = 0;
    while (!q.isEmpty()) {
      Pair front = q.remove();
      int dist = front.dist;
      time = Math.max(time, dist);
      TreeNode node = front.node;
      if (node.left != null && !brund.contains(node.left)) {
        q.add(new Pair(node.left, dist + 1));
        brund.add(node.left);
      }
      if (node.right != null && !brund.contains(node.right)) {
        q.add(new Pair(node.right, dist + 1));
        brund.add(node.right);
      }

      if (parent.containsKey(node) && !brund.contains(parent.get(node))) {
        q.add(new Pair(parent.get(node), dist + 1));
        brund.add(parent.get(node));
      }
    }
    return time;
  }
  private void dfs(TreeNode root, int target) {
    if (root == null) {
      return;
    }
    if (root.val == target) {
      start = root;
    }
    if (root.left != null) {
      parent.put(root.left, root);
    }
    if (root.right != null) {
      parent.put(root.right, root);
    }
    dfs(root.left, target);
    dfs(root.right, target);
  }
}