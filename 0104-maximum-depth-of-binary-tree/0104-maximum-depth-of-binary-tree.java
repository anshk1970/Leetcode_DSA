class Solution {
    private int answer;
    public void maxDepthHelper(TreeNode node, int depth){
          if(node==null) return;
        
        answer = Math.max(answer,depth);

        maxDepthHelper(node.left,depth+1);
        maxDepthHelper(node.right,depth+1);
    }
    public int maxDepth(TreeNode root) {
      answer = 0;
      maxDepthHelper(root,1);
      return answer;
        
    }
}