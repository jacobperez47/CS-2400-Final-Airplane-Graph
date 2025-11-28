public final class MinHeap<T extends Comparable<? super T>> implements MinHeapInterface<T> {

    private static final int DEFAULT_CAPACITY = 25;
    private static final int MAX_CAPACITY = 10000;
    private final T[] heap;
    private int lastIndex;
    private boolean integrityOk = false;

    public MinHeap(int initialCapacity) {
        if (initialCapacity < DEFAULT_CAPACITY) {
            initialCapacity = DEFAULT_CAPACITY;
        } else
            checkCapacity(initialCapacity);

        @SuppressWarnings("unchecked")
        T[] temp = (T[]) new Comparable[initialCapacity + 1];
        heap = temp;
        lastIndex = 0;
        integrityOk = true;
    }

    public MinHeap() {
        this(DEFAULT_CAPACITY);
    }

    public MinHeap(T[] entries) {
        this(entries.length);
        lastIndex = entries.length;
        checkCapacity(entries.length);

        System.arraycopy(entries, 0, heap, 1, entries.length);

        for (int i = lastIndex / 2; i > 0; i--) {
            reheap(i);
        }
    }

    @Override
    public void add(T newEntry) {
        checkIntegrity();
        int newIndex = lastIndex + 1;
        int parentIndex = newIndex / 2;
        while (parentIndex > 0 && newEntry.compareTo(heap[parentIndex]) < 0) {
            heap[newIndex] = heap[parentIndex];
            newIndex = parentIndex;
            parentIndex = newIndex / 2;
        }

        heap[newIndex] = newEntry;
        lastIndex++;
        checkCapacity(lastIndex);

    }

    @Override
    public T getMin() {
        checkIntegrity();
        T root = null;
        if (!isEmpty()) {
            root = heap[1];
        }
        return root;
    }


    @Override
    public T removeMin() {
        checkIntegrity();
        T root = null;

        if (!isEmpty()) {
            root = heap[1];
            heap[1] = heap[lastIndex];
            lastIndex--;
            reheap(1);
        }
        return root;
    }

    @Override
    public boolean isEmpty() {
        return lastIndex < 1;
    }

    @Override
    public int getSize() {
        return lastIndex;
    }

    @Override
    public void clear() {
        checkIntegrity();
        while (lastIndex > -1) {
            heap[lastIndex] = null;
            lastIndex--;
        }
        lastIndex = 0;
    }

    public static <T extends Comparable<? super T>> void heapSort(T[] entries, int n) {
        for (int rootIndex = n / 2 - 1; rootIndex >= 0; rootIndex--) {
            reheap(entries, rootIndex, n - 1);
        }

        swap(entries, 0, n - 1);

        for (int lastIndex = n - 2; lastIndex >= 0; lastIndex--) {
            reheap(entries, 0, lastIndex);
            swap(entries, 0, lastIndex);
        }
    }

    private static <T> void swap(T[] array, int int1, int int2) {
        T temp = array[int1];
        array[int1] = array[int2];
        array[int2] = temp;
    }

    private static <T extends Comparable<? super T>> void reheap(T[] heap, int rootIndex, int lastIndex) {
        boolean done = false;
        T orphan = heap[rootIndex];
        int leftChildIndex = 2 * rootIndex;

        while (!done && leftChildIndex <= lastIndex) {

            int largerChildIndex = leftChildIndex;
            int rightChildIndex = leftChildIndex + 1;

            if (rightChildIndex <= lastIndex && heap[rightChildIndex].compareTo(heap[largerChildIndex]) < 0) {
                largerChildIndex = rightChildIndex;
            }

            if (orphan.compareTo(heap[largerChildIndex]) < 0) {
                heap[rootIndex] = heap[largerChildIndex];
                rootIndex = largerChildIndex;
                leftChildIndex = 2 * rootIndex;
            } else
                done = true;
        }
        heap[rootIndex] = orphan;
    }

    private void reheap(int rootIndex) {
        boolean done = false;
        T orphan = heap[rootIndex];
        int leftChildIndex = 2 * rootIndex;

        while (!done && leftChildIndex <= lastIndex) {

            int largerChildIndex = leftChildIndex;
            int rightChildIndex = leftChildIndex + 1;

            if (rightChildIndex <= lastIndex && heap[rightChildIndex].compareTo(heap[largerChildIndex]) < 0) {
                largerChildIndex = rightChildIndex;
            }

            if (orphan.compareTo(heap[largerChildIndex]) > 0) {

                heap[rootIndex] = heap[largerChildIndex];
                rootIndex = largerChildIndex;
                leftChildIndex = 2 * rootIndex;
            } else
                done = true;
        }
        heap[rootIndex] = orphan;
    }

    private void checkCapacity(int newCapacity) {
        if (newCapacity > MAX_CAPACITY) {
            throw new RuntimeException("Tried to create a heap that exceeds maximum size.");
        }
    }

    private void checkIntegrity() {
        if (!integrityOk) {
            throw new IllegalStateException("Integrity check failed");
        }
    }
}
