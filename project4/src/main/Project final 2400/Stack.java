import java.util.Arrays;
import java.util.EmptyStackException;

public class Stack<T> implements StackInterface<T> {
    private T[] stack; //Array of stack entries
    private int top; //index of top entry
    private boolean integrityOk = false; // integrity status
    private static final int DEFAULT_CAPACITY = 50; //default capacity of stack
    private static final int MAX_CAPACITY = 10000; // max capacity of stack

    /**
     * Creates an empty stack with a default capacity of 50
     */
    public Stack() {
        integrityOk = false;
        @SuppressWarnings("unchecked")
        T[] tempStack = (T[]) new Object[DEFAULT_CAPACITY];
        stack = tempStack;
        top = -1;
        integrityOk = true;
    }

    /**
     * Creates an empty stack having a given initial capacity.
     *
     * @param capacity The integer capacity desired.
     */
    public Stack(int capacity) {
        integrityOk = false;
        checkCapacity(capacity);
        @SuppressWarnings("unchecked")
        T[] tempStack = (T[]) new Object[capacity];
        stack = tempStack;
        top = -1;
        integrityOk = true;

    }

    /**
     * Gets the current number of entries in this bag.
     *
     * @param The integer capacity to check
     */
    private void checkCapacity(int capacity) {
        if (capacity > MAX_CAPACITY) {
            throw new IllegalStateException("Attempt to create a stack whose " +
                    "capacity exeeds allowed " +
                    "maximum of " + MAX_CAPACITY);
        }
    } // end checkCapacity

    /**
     * Pushes an element onto the top of the stack.
     *
     * @param newEntry the element to push onto the stack.
     */
    @Override
    public void push(T newEntry) {
        checkIntegrity();
        ensureCapacity();
        stack[top + 1] = newEntry;
        top++;
    }

    /**
     * Removes and returns the element from the top of the stack.
     *
     * @return the element removed from the top of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    @Override
    public T pop() {
        checkIntegrity();
        if (isEmpty()) {
            throw new EmptyStackException();
        } else {
            T Top = stack[top];
            stack[top--] = null;
            return Top;
        }
    }

    /**
     * Returns the element at the top of the stack without removing it.
     *
     * @return the element at the top of the stack.
     * @throws EmptyStackException if the stack is empty.
     */
    @Override
    public T peek() {
        checkIntegrity();
        if (isEmpty()) {
            throw new EmptyStackException();
        } else {
            return stack[top];
        }

    }

    /**
     * Checks if the stack is empty.
     *
     * @return true if the stack is empty, false otherwise.
     */
    @Override
    public boolean isEmpty() {
        return top < 0;
    }

    /**
     * Removes all the elements of the stack
     */
    @Override
    public void clear() {
        while (!isEmpty()) {
            pop();
        }
    }

    // Throws an exception if this object is not initialized.
    private void checkIntegrity() {
        if (!integrityOk) {
            throw new SecurityException("ArrayStack object is corrupt.");
        }
    }

    //If stack is full then double its capacity
    private void ensureCapacity() {
        if (top >= stack.length - 1) // If array is full, double its size
        {
            int newLength = 2 * stack.length;
            checkCapacity(newLength);
            stack = Arrays.copyOf(stack, newLength);
        }
    }


}