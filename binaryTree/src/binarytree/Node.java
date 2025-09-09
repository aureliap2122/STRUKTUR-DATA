package binarytree;
public class Node {
    private int value;
    public Node leftChild;
    public Node rightChild;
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
