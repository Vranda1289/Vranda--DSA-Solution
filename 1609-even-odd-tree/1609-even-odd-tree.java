
class Solution {
    public boolean isEvenOddTree(TreeNode root) {
        if(root == null) return false;

        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        int level = 0;

        while(!q.isEmpty()) {
            int size = q.size();
            int prev = level % 2 == 0 ? Integer.MIN_VALUE : Integer.MAX_VALUE;

            for(int i = 0; i < size; i++) {
                TreeNode curr = q.poll();

                if(level % 2 == 0) {
                    if(curr.val % 2 == 0 || curr.val <= prev) {
                        return false;
                    }
                } 
                else {
                    if(curr.val % 2 != 0 || curr.val >= prev) {
                        return false;
                    }
                }

                prev = curr.val;

                if(curr.left != null) q.add(curr.left);
                if(curr.right != null) q.add(curr.right);
            }
            level++;
        }
        return true;
    }
}
