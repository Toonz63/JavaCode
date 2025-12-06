// Phoenix Toon
public class GenericLinkedList <T> {
	// Node is private and minimal
    private static class Node<E> {
        E data;
        Node<E> next;
        Node(E d) { data = d; }
    }
    private Node<T> head;
    private Node<T> tail;
    private int size;
    public GenericLinkedList() {
        clear();
    }
    public void clear() {
        head = tail = null;
        size = 0;
    }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }
    // Add to end (preserves file order)
    public void addLast(T item) {
        Node<T> n = new Node<>(item);
        if (head == null) {
            head = tail = n;
        } else {
            tail.next = n;
            tail = n;
        }
        size++;
    }
    public void forEach(Visitor<T> visitor) {
        Node<T> cur = head;
        while (cur != null) {
            visitor.accept(cur.data);
            cur = cur.next;
        }
    }
    public GenericLinkedList<T> filter(Predicate<T> predicate) {
        GenericLinkedList<T> out = new GenericLinkedList<>();
        forEach(item -> {
            if (predicate.test(item)) out.addLast(item);
        });
        return out;
    }
    public String[] mapToStringArray(Mapper<T> mapper) {
        String[] arr = new String[size];
        final int[] i = {0};
        forEach(it -> arr[i[0]++] = mapper.map(it));
        return arr;
    }
    public interface Visitor<E> { void accept(E item); }
    public interface Predicate<E> { boolean test(E item); }
    public interface Mapper<E> { String map(E item); }
}