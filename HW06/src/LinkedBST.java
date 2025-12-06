// PT - Phoenix Toon
// Generic Linked Binary Search Tree with core ops used by the Shape app.
public class LinkedBST<T extends Comparable<T>> {

    private class Node {
        T data;
        Node leftChild;
        Node rightChild;
        Node(T d) { data = d; }
    }

    private Node root;

    public LinkedBST() { root = null; }

    // ---- Add (no duplicates when compareTo == 0)
    public void add(T aData) {
        root = add(root, aData);
    }
    private Node add(Node n, T d) {
        if (n == null) return new Node(d);
        int cmp = d.compareTo(n.data);
        if (cmp < 0) n.leftChild  = add(n.leftChild, d);
        else if (cmp > 0) n.rightChild = add(n.rightChild, d);
        // if equal, ignore (no duplicates)
        return n;
    }

    // ---- Search
    public boolean search(T aData) { return search(root, aData); }
    private boolean search(Node n, T d) {
        if (n == null) return false;
        int cmp = d.compareTo(n.data);
        if (cmp < 0) return search(n.leftChild, d);
        if (cmp > 0) return search(n.rightChild, d);
        return true;
    }

    // ---- Remove (standard BST remove by key)
    public void remove(T aData) { root = remove(root, aData); }
    private Node remove(Node n, T d) {
        if (n == null) return null;
        int cmp = d.compareTo(n.data);
        if (cmp < 0) n.leftChild  = remove(n.leftChild, d);
        else if (cmp > 0) n.rightChild = remove(n.rightChild, d);
        else {
            // found it
            if (n.rightChild == null) return n.leftChild;
            if (n.leftChild  == null) return n.rightChild;
            // two children: replace with inorder successor (min of right)
            Node m = findMin(n.rightChild);
            n.data = m.data;
            n.rightChild = remove(n.rightChild, m.data);
        }
        return n;
    }

    private Node findMin(Node n) {
        if (n == null) return null;
        while (n.leftChild != null) n = n.leftChild;
        return n;
    }

    private Node findMaxNode(Node n) {
        if (n == null) return null;
        while (n.rightChild != null) n = n.rightChild;
        return n;
    }

    // ---- Max key (for Shapes: max area)
    public T max() {
        Node m = findMaxNode(root);
        return (m == null) ? null : m.data;
    }

    // ---- Remove all keys strictly greater than a pivot (used for “remove > area”)
    public void removeGreaterThan(T pivot) {
        root = removeGreaterThan(root, pivot);
    }
    private Node removeGreaterThan(Node n, T pivot) {
        if (n == null) return null;
        int cmp = n.data.compareTo(pivot);
        if (cmp > 0) {
            // current node and its right subtree are > pivot; keep pruning left
            return removeGreaterThan(n.leftChild, pivot);
        } else {
            // current node <= pivot; keep it, but prune its right side
            n.rightChild = removeGreaterThan(n.rightChild, pivot);
            return n;
        }
    }

    // ---- Traversals (print)
    public void printPreOrder()  { printPreOrder(root); }
    public void printInOrder()   { printInOrder(root); }
    public void printPostOrder() { printPostOrder(root); }

    private void printPreOrder(Node n) {
        if (n == null) return;
        System.out.println(n.data);
        printPreOrder(n.leftChild);
        printPreOrder(n.rightChild);
    }
    private void printInOrder(Node n) {
        if (n == null) return;
        printInOrder(n.leftChild);
        System.out.println(n.data);
        printInOrder(n.rightChild);
    }
    private void printPostOrder(Node n) {
        if (n == null) return;
        printPostOrder(n.leftChild);
        printPostOrder(n.rightChild);
        System.out.println(n.data);
    }

    // ---- In-order file write helper (no arrays/lists)
    public interface Visitor<T> { void visit(T value); }

    public void forEachInOrder(Visitor<T> v) { forEachInOrder(root, v); }
    private void forEachInOrder(Node n, Visitor<T> v) {
        if (n == null) return;
        forEachInOrder(n.leftChild, v);
        v.visit(n.data);
        forEachInOrder(n.rightChild, v);
    }
}