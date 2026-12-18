class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> result=new ArrayList<>();

        if (root == null) {
            return result;
        }
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            ArrayList<Integer> sublist=new ArrayList<>();
            int n=q.size();
            for(int i=0;i<n;i++){
                TreeNode node = q.poll();
                sublist.add(node.val);
            
           if (node.left != null) {
                    q.add(node.left);
            }
             if (node.right != null) {
                    q.add(node.right);
            }
            }
            result.add(sublist);
        }
        return result;
    }
}