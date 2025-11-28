public class PriorityQueue<T extends Comparable<? super T>> implements PriorityQueueInterface<T> {
    private MinHeapInterface<T> minHeap;

    @SuppressWarnings("unchecked")
    public PriorityQueue() {
        minHeap = new MinHeap();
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
        return minHeap.getMin();
    }

    @Override
    public boolean isEmpty() {
        return minHeap.isEmpty();
    }

    @Override
    public int getSize() {
        return minHeap.getSize();
    }

    @Override
    public void clear() {
        minHeap.clear();
    }

    /**
     * Inner MinHeap class to manage the heap structure and operations.
     */
    private class MinHeap<T extends Comparable<? super T>> implements MinHeapInterface<T> {
        private T[] heap; // Array to store heap entries
        private int lastIndex; // Index of the last entry
        private boolean integrityOK;
        private static final int DEFAULT_CAPACITY = 25;
        private static final int MAX_CAPACITY = 10000;

        @SuppressWarnings("unchecked")
        public MinHeap() {
            heap = (T[]) new Comparable[DEFAULT_CAPACITY + 1];
            lastIndex = 0;
            integrityOK = true;
        }

        public void add(T newEntry) {
            checkIntegrity();
            if (lastIndex >= heap.length - 1) {
                doubleCapacity();
            }

            lastIndex++;
            heap[lastIndex] = newEntry;
            int currentIndex = lastIndex;
            int parentIndex = currentIndex / 2;

            // Bubble up
            while (parentIndex > 0 && heap[currentIndex].compareTo(heap[parentIndex]) < 0) {
                swap(currentIndex, parentIndex);
                currentIndex = parentIndex;
                parentIndex = currentIndex / 2;
            }
        }

        public T removeMin() {
            checkIntegrity();
            if (isEmpty()) {
                return null;
            }

            T root = heap[1];
            heap[1] = heap[lastIndex];
            heap[lastIndex] = null;
            lastIndex--;

            // Bubble down
            int currentIndex = 1;
            boolean heapified = false;

            while (!heapified) {
                int leftChildIndex = 2 * currentIndex;
                int rightChildIndex = leftChildIndex + 1;
                int smallestIndex = currentIndex;

                if (leftChildIndex <= lastIndex && heap[leftChildIndex].compareTo(heap[smallestIndex]) < 0) {
                    smallestIndex = leftChildIndex;
                }

                if (rightChildIndex <= lastIndex && heap[rightChildIndex].compareTo(heap[smallestIndex]) < 0) {
                    smallestIndex = rightChildIndex;
                }

                if (smallestIndex != currentIndex) {
                    swap(currentIndex, smallestIndex);
                    currentIndex = smallestIndex;
                } else {
                    heapified = true;
                }
            }

            return root;
        }

        public T getMin() {
            checkIntegrity();
            T root = null;
            if (!isEmpty()) {
                root = heap[1];
            }
            return root;
        }

        public boolean isEmpty() {
            return lastIndex < 1;
        }

        public int getSize() {
            return lastIndex;
        }

        public void clear() {
            checkIntegrity();
            for (int i = 1; i <= lastIndex; i++) {
                heap[i] = null;
            }
            lastIndex = 0;
        }

        // Private helper methods

        private void doubleCapacity() {
            checkIntegrity();
            if (heap.length - 1 >= MAX_CAPACITY) {
                throw new IllegalStateException("MaxHeap has reached max capacity");
            }

            @SuppressWarnings("unchecked")
            T[] oldHeap = heap;
            int newLength = Math.min(2 * oldHeap.length, MAX_CAPACITY + 1);
            heap = (T[]) new Comparable[newLength];
            System.arraycopy(oldHeap, 0, heap, 0, oldHeap.length);
        }

        private void swap(int index1, int index2) {
            T temp = heap[index1];
            heap[index1] = heap[index2];
            heap[index2] = temp;
        }

        private void checkIntegrity() {
            if (!integrityOK) {
                throw new SecurityException("Heap is corrupted.");
            }
        }


    }


}
