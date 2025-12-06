// Phoenix Toon
public class GenLL<T> {
    private class ListNode {
        T data;
        ListNode link;
        ListNode(T d, ListNode l) { data = d; link = l; }
    }
    private ListNode head;
    private int size;
    public GenLL() { head = null; size = 0; }
    // Add to end (stable insertion order; no sorting required)
    public void add(T aData) {
        ListNode newNode = new ListNode(aData, null);
        if (head == null) { head = newNode; size = 1; return; }
        ListNode temp = head;
        while (temp.link != null) temp = temp.link;
        temp.link = newNode;
        size++;
    }
    // Remove first occurrence using equals; returns true if removed
    public boolean remove(T aData) {
        if (head == null) return false;
        if (head.data.equals(aData)) { head = head.link; size--; return true; }
        ListNode prev = head, cur = head.link;
        while (cur != null) {
            if (cur.data.equals(aData)) {
                prev.link = cur.link;
                size--;
                return true;
            }
            prev = cur;
            cur = cur.link;
        }
        return false;
    }
    public boolean contains(T aData) {
        ListNode temp = head;
        while (temp != null) {
            if (temp.data.equals(aData)) return true;
            temp = temp.link;
        }
        return false;
    }
    public void clear() { head = null; size = 0; }
    public int size() { return size; }
    public interface Visitor<T> { void visit(T item); }
    public void forEach(Visitor<T> v) {
        ListNode temp = head;
        while (temp != null) { v.visit(temp.data); temp = temp.link; }
    }
}