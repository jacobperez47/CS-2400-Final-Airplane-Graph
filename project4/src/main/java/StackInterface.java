//
//  Name:       Perez, Jacob
//  Project:    2
//  Due:        10/21
//  Course:     cs-2400-01-f24
//
//  Description: An implementation of the stack interface

import java.util.EmptyStackException;

public interface StackInterface<T> {

    /**
     * Adds a new entry to the top of this stack
     *
     * @param newEntry An object to be added to the stack
     */
    void push(T newEntry);

    /**
     * Removes and returns this stack's top entry
     *
     * @return The object at the top of the stack
     * @throws EmptyStackException if the stack is empty before the operation
     */
    T pop();

    /**
     * Retrieves this stack's top entry
     *
     * @return The object at the top of the stack
     * @throws EmptyStackException if the stack is empty
     */
    T peek();

    /**
     * Detects whether the stack is empty
     *
     * @return true if the stack is empty
     */
    boolean isEmpty();

    /**
     * Removes all entries from this stack
     */
    void clear();
}

