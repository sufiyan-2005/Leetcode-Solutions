
class BSTIterator {

    Stack<TreeNode> stack = new Stack<>();

    public BSTIterator(TreeNode root) {

        pushAllLeft(root);

    }

    public void pushAllLeft(TreeNode node) {

        while (node != null) {

            stack.push(node);

            node = node.left;

        }

    }

    public int next() {

        TreeNode curr = stack.pop();

        if (curr.right != null) {

            pushAllLeft(curr.right);

        }

        return curr.val;

    }

    public boolean hasNext() {

        return !stack.isEmpty();

    }
}
