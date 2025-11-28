//  Name:       Perez, Jacob
//  Project:    4
//  Due:        12/06
//  Course:     cs-2400-01-f24
//
//  Description: Interface for MinHeap
public interface MinHeapInterface<T extends Comparable<? super T>> {

    /** Adds a new entry to this heap.
     @param newEntry  An object to be added. */
    void add(T newEntry);

    /** Retrieves the largest item in this heap.
     @return  Either the largest object in the heap or,
     if the heap is empty, null. */
    T getMin();

    /** Removes and returns the largest item in this heap.
     @return   Either the largest object in the heap or,
     if the heap is empty before the operation, null. */
    T removeMin();

    /** Detects whether this heap is empty.
     * @return  True if the heap is empty, or false otherwise. */
    boolean isEmpty();

    /** Gets the size of this heap.
    @return  The number of entries currently in the heap. */
    int getSize();

    /** Removes all entries from this heap. */
    void clear();
}
