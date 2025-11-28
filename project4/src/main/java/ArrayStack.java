//
//  Name:       Perez, Jacob
//  Project:    4
//  Due:        12/06
//  Course:     cs-2400-01-f24
//
//  Description: An array based implementation of the stack ADT

import java.util.Arrays;
import java.util.EmptyStackException;


public final class ArrayStack<T> implements StackInterface<T> {

    private static final int DEFAULT_CAPACITY = 50;
    private static final int MAX_CAPACITY = 10000;
    private T[] stack;
    private int topIndex;
    private boolean integrityOk;

    /**
     * Default constructor that creates stack with a default capacity of 50
     */
    public ArrayStack() {
        this(DEFAULT_CAPACITY);
    }


    /**
     * Constructor that sets the capacity to capacity parameter
     * capacity must be lower than max capacity which is 10000
     *
     * @param capacity desired capacity
     */
    public ArrayStack(int capacity) {
        integrityOk = false;
        checkCapacity(capacity);

        @SuppressWarnings("uncecked")
        T[] tempStack = (T[]) new Object[capacity];
        stack = tempStack;
        topIndex = -1;
        integrityOk = true;
    }

    /**
     * pushes new entry to the top of stack
     * throws illegalStateException if stack is over max capacity
     *
     * @param newEntry An object to be added to the stack
     */
    @Override
    public void push(T newEntry) {
        checkIntegrity();
        ensureCapacity();
        topIndex++;
        stack[topIndex] = newEntry;
    }

    /**
     * Removes top entry from stack
     * Throws EmptyStackException if you try to pop from an empty stack
     *
     * @return T returns the object that was just removed
     */
    @Override
    public T pop() {

        checkIntegrity();
        if (isEmpty())
            throw new EmptyStackException();
        else {
            T top = stack[topIndex];
            stack[topIndex] = null;
            topIndex--;
            return top;
        }
    }

    /**
     * looks at top entry of stack without removing it
     *
     * @return returns top entry of stack
     */
    @Override
    public T peek() {
        checkIntegrity();
        if (isEmpty())
            throw new EmptyStackException();
        else
            return stack[topIndex];
    }

    /**
     * checks if stack is empty
     *
     * @return returns true if empty, false if not
     */
    @Override
    public boolean isEmpty() {
        return topIndex < 0;
    }

    /**
     * removes all entries from stack
     */
    @Override
    public void clear() {
        while (!isEmpty()) {
            pop();
        }
    }

    private void checkIntegrity() {
        if (!integrityOk) {
            throw new SecurityException("Integrity check failed");
        }
    }

    private void checkCapacity(int desiredCapacity) {
        if (desiredCapacity > MAX_CAPACITY) {
            throw new IllegalStateException("Attempt to create a stack whose capacity exceeds allowed maximum of " + MAX_CAPACITY);
        }
    }

    private void ensureCapacity() {

        if (topIndex == stack.length - 1) {
            int newCapacity = stack.length * 2;
            checkCapacity(newCapacity);
            stack = Arrays.copyOf(stack, newCapacity);
        }
    }

}

