package binarytree;

public class Node {
        private int value;
        public binarytree.Node leftChild;
        public binarytree.Node rightChild;
        public Node(int value) {
            this.value = value;
        }

        public int getValue() {
            return value;
        }

        public void setValue(int value) {
            this.value = value;

        }
    }
