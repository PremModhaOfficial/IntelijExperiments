package org.example.COLLECTS.Tree;

public class NodeTree extends AbstractNodalTree {

    NodeTree() {
    }

    public boolean add(int data) {
        return add(root, data);
    }

    private boolean add(TreeNode treeNode, int data) {
        System.out.println(data + "<--< add");
        if (root == null) {
            root = new TreeNode(data);
            return true;
        }
        if (treeNode == null) {
            throw new NullPointerException();
        }
        if (treeNode.data < data) {
            return add(treeNode.left, data);
        } else if (treeNode.data > data) {
            return add(treeNode.right, data);
        } else {
            return false;
        }
    }

}

class TreeTest {
    public static void main(String[] args) {
        System.out.println();
    }
}
