// PT — Phoenix Toon
public class LinkedBST<T extends Comparable<T>> {
    private class Node {
        T data;
        Node leftChild;
        Node rightChild;
        Node(T aData) { data = aData; }
    }
    private Node root;
    public LinkedBST() { 
    	root = null; 
    }
    public void add(T aData) {
        root = add(root, aData);
    }
    private Node add(Node aNode, T aData) {
        if (aNode == null) return new Node(aData);
        int cmp = aData.compareTo(aNode.data);
        if (cmp < 0) aNode.leftChild  = add(aNode.leftChild, aData);
        else if (cmp > 0) aNode.rightChild = add(aNode.rightChild, aData);
        // equal => ignore to avoid duplicates
        return aNode;
    }
    // ---- Search
    public boolean search(T aData) { 
    	return search(root, aData); 
    }
    private boolean search(Node aNode, T aData) {
        if (aNode == null) return false;
        int cmp = aData.compareTo(aNode.data);
        if (cmp < 0) return search(aNode.leftChild, aData);
        if (cmp > 0) return search(aNode.rightChild, aData);
        return true;
    }
    // ---- Remove (standard BST removal)
    public void remove(T aData) { 
    	root = remove(root, aData); 
    }
    private Node remove(Node aNode, T aData) {
        if (aNode == null) return null;
        int cmp = aData.compareTo(aNode.data);
        if (cmp < 0) aNode.leftChild  = remove(aNode.leftChild, aData);
        else if (cmp > 0) aNode.rightChild = remove(aNode.rightChild, aData);
        else {
            // found
            if (aNode.rightChild == null) return aNode.leftChild;
            if (aNode.leftChild  == null) return aNode.rightChild;
            // two children: replace with inorder successor
            Node minRight = findMin(aNode.rightChild);
            aNode.data = minRight.data;
            aNode.rightChild = remove(aNode.rightChild, minRight.data);
        }
        return aNode;
    }
    private Node findMin(Node aNode) {
        while (aNode != null && aNode.leftChild != null) aNode = aNode.leftChild;
        return aNode;
    }
    // ---- Traversals
    public void printPreorder() { 
    	printPreorder(root); 
    }
    private void printPreorder(Node aNode) {
        if (aNode == null) return;
        System.out.println(aNode.data);
        printPreorder(aNode.leftChild);
        printPreorder(aNode.rightChild);
    }
    public void printInOrder() { 
    	printInOrder(root); 
    }
    public void printInOrder(Node aNode) {
        if (aNode == null) return;
        printInOrder(aNode.leftChild);
        System.out.println(aNode.data);
        printInOrder(aNode.rightChild);
    }
    public void printPostOrder() { 
    	printPostOrder(root); 
    }
    private void printPostOrder(Node aNode) {
        if (aNode == null) return;
        printPostOrder(aNode.leftChild);
        printPostOrder(aNode.rightChild);
        System.out.println(aNode.data);
    }
}
