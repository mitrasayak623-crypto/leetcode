class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();

        getLeaves(root1, a);
        getLeaves(root2, b);

        return a.equals(b);
    }

    public void getLeaves(TreeNode root, List<Integer> list) {
        if (root == null) return;

        if (root.left == null && root.right == null) {
            list.add(root.val);
            return;
        }

        getLeaves(root.left, list);
        getLeaves(root.right, list);
    }
}