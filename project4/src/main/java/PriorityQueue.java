public class PriorityQueue<T extends Comparable<? super T>> implements PriorityQueueInterface<T> {

    private MinHeapInterface<T> minHeap;

    public PriorityQueue() {
        minHeap = new MinHeap<>();
    }

    public PriorityQueue(int capacity) {
        minHeap = new MinHeap<>(capacity);
    }

    @Override
    public void add(T newEntry) {
        minHeap.add(newEntry);
    }

    @Override
    public T remove() {
        return minHeap.removeMin();
    }

    @Override
    public T peek() {
        if (minHeap.isEmpty()) {
            throw new ArrayIndexOutOfBoundsException("Queue is Empty");
        }
        return minHeap.getMin();
    }

    @Override
    public boolean isEmpty() {
        return minHeap.isEmpty();
    }

    @Override
    public void clear() {
        minHeap.clear();
    }

    private void resize(int newCapacity) {
        T[] entries = (T[]) new Object[minHeap.getSize()];
        int i = 0;
        while (!minHeap.isEmpty()) {
            entries[i] = minHeap.removeMin();
            i++;
        }
        minHeap = new MinHeap<>(newCapacity);
        for (i = 0; i < entries.length; i++) {
            minHeap.add(entries[i]);
        }
    }


}
