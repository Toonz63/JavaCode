// Phoenix Toon
public class MinHeap<T extends Comparable<T>> {
    private T[] heap;
    private int lastIndex;           // index of first null (size)
    public static final int DEF_SIZE = 128;
    public MinHeap() {
        heap = (T[])(new Comparable[DEF_SIZE]);
        lastIndex = 0;
    }
    public MinHeap(int size) {
        if (size <= 0) size = DEF_SIZE;
        heap = (T[])(new Comparable[size]);
        lastIndex = 0;
    }
    private void ensureCapacity() {
        if (lastIndex < heap.length) return;
        T[] bigger = (T[])(new Comparable[Math.max(2, heap.length * 2)]);
        for (int i = 0; i < lastIndex; i++) bigger[i] = heap[i];
        heap = bigger;
    }
    public int size() { return lastIndex; }
    public boolean isEmpty() { return lastIndex == 0; }
    public T peek() { return lastIndex == 0 ? null : heap[0]; }
    public void add(T aData) {
        if (aData == null) return;
        ensureCapacity();
        heap[lastIndex] = aData;
        bubbleUp(lastIndex);
        lastIndex++;
    }
    public T remove() {
        if (lastIndex == 0) return null;
        T ret = heap[0];
        heap[0] = heap[lastIndex - 1];
        heap[lastIndex - 1] = null;
        lastIndex--;
        bubbleDown(0);
        return ret;
    }
    private void bubbleUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap[parent].compareTo(heap[index]) <= 0) break;
            swap(parent, index);
            index = parent;
        }
    }
    private void bubbleDown(int index) {
        while (index * 2 + 1 < lastIndex) {
            int left = index * 2 + 1;
            int right = left + 1;
            int small = left;
            if (right < lastIndex && heap[right].compareTo(heap[left]) < 0) small = right;
            if (heap[index].compareTo(heap[small]) <= 0) break;
            swap(index, small);
            index = small;
        }
    }
    private void swap(int i, int j) {
        T tmp = heap[i];
        heap[i] = heap[j];
        heap[j] = tmp;
    }
}