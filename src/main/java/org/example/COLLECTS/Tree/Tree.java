package org.example.COLLECTS.Tree;

public interface Tree {
    class TreeNode {
        public int data;
        public TreeNode right, left;

        public TreeNode(int data) {
            this.data = data;
        }
    }

    boolean insert(int value);

    boolean remove(int value);

    boolean search(int value);
}
