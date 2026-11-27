class Solution {
    public boolean isCompleteTree(TreeNode root) {
        int totalNodes = countNodes(root);
        return dfs(root, 1, totalNodes);
    }
    private int countNodes(TreeNode node) {
        if (node == null) {
            return 0;
        }
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    private boolean dfs(TreeNode node, int index, int totalNodes) {
        if (node == null) {
            return true;
        }
        // Agar current node ka index total nodes se zyada ho gaya,
        // iska matlab pehle koi node missing tha (gap hai) -> complete tree nahi hai
        if (index > totalNodes) {
            return false;
        }
        return dfs(node.left, 2 * index, totalNodes) &&
               dfs(node.right, 2 * index + 1, totalNodes);
    }
}