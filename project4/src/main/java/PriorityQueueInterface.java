public interface PriorityQueueInterface<T extends Comparable<? super T>> {
    /**
     * Adds a new entry to the back of the queue.
     *
     * @param newEntry the desired entry to be added
     */
    void add(T newEntry);

    /**
     * Removes and returns the entry at the front of the queue
     *
     * @return Returns the queue’s front entry. Throws an exception if the queue is
     * empty before the operation.
     */
    T remove();

    /**
     * Retrieves the queue’s front entry without changing
     * the queue in any way.
     *
     * @return Returns the queue’s front entry. Throws an exception
     * if the queue is empty
     */
    T peek();

    /**
     * Detects whether the queue is empty
     *
     * @return Returns true if the queue is empty
     */
    boolean isEmpty();

    /**
     * Removes all entries from the queue.
     */
    void clear();
}