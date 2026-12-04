package microsoft.binarytree;

import java.util.*;

public class ConstructBinaryTreeFromPreOrderAndPostOrderTraversal {

    private TreeNode root = null;

    static class TreeNode {
        private int val;
        private TreeNode left;
        private TreeNode right;
        TreeNode(int val) { this.val = val; }
    }

    public TreeNode constructFromPrePost(int[] preorder, int[] postorder) {
        if (preorder.length == 1) {
            return new TreeNode(preorder[0]);
        }
        processToConstructTree(preorder, postorder);
        return root;
    }

    private void processToConstructTree(int[] preorder, int[] postorder) {
        Map<Integer, Integer> mapping = new HashMap<>();
        for (int i = 0; i < preorder.length; i++) {
            mapping.put(preorder[i], i);
        }

        Stack<TreeNode> stack = new Stack<>();
        Set<Integer> visitedPreOrderIndexes = new HashSet<>();
        int j = postorder.length - 1;
        while (j >= 0) {
            if (j == postorder.length - 1) {
                root = new TreeNode(postorder[postorder.length - 1]);
                visitedPreOrderIndexes.add(mapping.get(postorder[postorder.length - 1]));
                stack.push(root);
            } else {
                int indexFromPreOrder = mapping.get(postorder[j]);
                TreeNode peekedNode = stack.peek();

                if (indexFromPreOrder == preorder.length - 1 || mapping.containsKey(indexFromPreOrder + 1)) {
                    if (peekedNode.right == null) {
                        peekedNode.right = new TreeNode(postorder[j]);
                        visitedPreOrderIndexes.add(indexFromPreOrder);
                    } else {
                        peekedNode.left = new TreeNode(postorder[j]);
                        visitedPreOrderIndexes.add(indexFromPreOrder);
                    }
                    j--;
                } else {
                    if (peekedNode.right == null && peekedNode.left == null) {
                        peekedNode.right = new TreeNode(postorder[j]);
                        stack.push(peekedNode.right);
                        visitedPreOrderIndexes.add(indexFromPreOrder);
                        j--;
                    } else if (peekedNode.right != null && peekedNode.left == null) {
                        peekedNode.left = new TreeNode(postorder[j]);
                        stack.push(peekedNode.left);
                        visitedPreOrderIndexes.add(indexFromPreOrder);
                        j--;
                    } if (peekedNode.right != null && peekedNode.left != null) {
                        stack.pop();
                    }
                }
            }
        }
    }
}
