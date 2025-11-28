/*
   Name: Kakumani, Sahith
   Project: 2
   Due: 10/21/24
   Course: CS 2400-01-f24
   
   Description: 
   This is the interface for the stack adt
*/
//start StackInterface
public interface StackInterface<T> {
    /**
     * Pushes an element onto the top of the stack.
     *
     * @param newEntry the element to push onto the stack.
     */
    public void push(T newEntry);

    /**
     * Removes and returns the element from the top of the stack.
     *
     * @return the element removed from the top of the stack.
     */
    public T pop();

    /**
     * Returns the element at the top of the stack without removing it.
     *
     * @return the element at the top of the stack
     */
    public T peek();

    /**
     * Checks if the stack is empty.
     *
     * @return true if the stack is empty, false otherwise.
     */
    public boolean isEmpty();

    /**
     * Removes all the elements of the stack
     */
    public void clear();
}
//end StackInterface