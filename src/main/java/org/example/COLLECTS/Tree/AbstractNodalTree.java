package org.example.COLLECTS.Tree;

public class AbstractNodalTree implements Tree {

    TreeNode root;
    int totalNodes = 0;

    @Override
    public boolean insert(int value) {
        TreeNode n = new TreeNode(value);
        if (root == null) {
            root = n;
            totalNodes++;
            return true;
        }

        return true;
    }

    @Override
    public boolean remove(int value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'remove'");
    }

    @Override
    public boolean search(int value) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'search'");
    }

}
