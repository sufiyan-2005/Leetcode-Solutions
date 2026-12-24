class Solution {
    int ans = -1;

    public int kthAncestor(Node root, int k, int node) {

        find(root, k, node);

        return ans;
    }

    public int find(Node root, int k, int node) {

        if(root == null) {
            return -1;
        }

        if(root.data == node) {
            return 0;
        }

        int leftDist = find(root.left, k, node);
        int rightDist = find(root.right, k, node);

        if(leftDist != -1) {
            if(leftDist + 1 == k) {
                ans = root.data;
            }
            return leftDist + 1;
        }

        if(rightDist != -1) {
            if(rightDist + 1 == k) {
                ans = root.data;
            }
            return rightDist + 1;
        }

        return -1;
    }
}
