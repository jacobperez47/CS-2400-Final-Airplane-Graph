import java.util.Iterator;
import java.util.NoSuchElementException;


public class LinkedListWithIterator<T> implements ListWithIteratorInterface<T> {

    private Node firstNode;
    private int numOfEntries;

    public LinkedListWithIterator() {
        firstNode = null;
        numOfEntries = 0;
    }

    private class Node {
        private T data;
        private Node next;

        private Node(T dataPortion) {
            this(dataPortion, null);
        }

        private Node(T dataPortion, Node nextNode) {
            data = dataPortion;
            next = nextNode;
        }
    }


    @Override
    public void add(T newEntry) {
        Node newNode = new Node(newEntry);
        if (isEmpty()) {
            firstNode = newNode;
        } else {
            Node lastNode = getNodeAt(numOfEntries);
            lastNode.next = newNode;
        }
        numOfEntries++;

    }


    @Override
    public void add(int newPosition, T newEntry) {
        if (newPosition >= 1 && newPosition <= numOfEntries + 1) {
            Node newNode = new Node(newEntry);
            if (newPosition == 1) {
                newNode.next = firstNode;
                firstNode = newNode;
            } else {
                Node nodeBefore = getNodeAt(newPosition - 1);
                newNode.next = nodeBefore.next;
                nodeBefore.next = newNode;
            }
            numOfEntries++;
        } else {
            throw new IndexOutOfBoundsException("Illegal position given to add operation.");
        }

    }


    @Override
    public T remove(int givenPosition) {
        if (givenPosition >= 1 && givenPosition <= numOfEntries) {
            T result;
            if (givenPosition == 1) {
                result = firstNode.data;
                firstNode = firstNode.next;
            } else {
                Node nodeBefore = getNodeAt(givenPosition - 1);
                Node nodeToRemove = nodeBefore.next;
                result = nodeToRemove.data;
                nodeBefore.next = nodeToRemove.next;
            }
            numOfEntries--;
            return result;
        } else {
            throw new IndexOutOfBoundsException("Illegal position given to remove operation.");
        }
    }


    @Override
    public void clear() {
        firstNode = null;
        numOfEntries = 0;

    }


    @Override
    public T replace(int givenPosition, T newEntry) {
        if (givenPosition >= 1 && givenPosition <= numOfEntries) {
            Node desiredNode = getNodeAt(givenPosition);
            T originalData = desiredNode.data;
            desiredNode.data = newEntry;
            return originalData;
        } else {
            throw new IndexOutOfBoundsException("Illegal position given to replace operation.");
        }
    }


    @Override
    public T getEntry(int givenPosition) {
        if (givenPosition >= 1 && givenPosition <= numOfEntries) {
            return getNodeAt(givenPosition).data;
        } else {
            throw new IndexOutOfBoundsException("Illegal position given to getEntry operation.");
        }
    }


    @Override
    public T[] toArray() {
        @SuppressWarnings("unchecked")
        T[] result = (T[]) new Object[numOfEntries];
        Node currentNode = firstNode;
        for (int index = 0; index < numOfEntries; index++) {
            result[index] = currentNode.data;
            currentNode = currentNode.next;
        }
        return result;
    }


    @Override
    public boolean contains(T anEntry) {
        boolean found = false;
        Node currentNode = firstNode;
        while (!found && (currentNode != null)) {
            if (anEntry.equals(currentNode.data)) {
                found = true;
            } else {
                currentNode = currentNode.next;
            }
        }
        return found;
    }


    @Override
    public int getLength() {
        return numOfEntries;
    }


    @Override
    public boolean isEmpty() {
        return numOfEntries == 0;
    }


    @Override
    public Iterator<T> iterator() {
        return new IteratorForLinkedList();
    }


    @Override
    public Iterator<T> getIterator() {
        return iterator();
    }

    private Node getNodeAt(int givenPosition) {
        if (givenPosition >= 1 && givenPosition <= numOfEntries) {
            Node currentNode = firstNode;
            for (int counter = 1; counter < givenPosition; counter++) {
                currentNode = currentNode.next;
            }
            return currentNode;
        } else {
            throw new IndexOutOfBoundsException("Illegal position given to getNodeAt operation.");
        }
    }

    private class IteratorForLinkedList implements Iterator<T> {
        private Node nextNode;

        private IteratorForLinkedList() {
            nextNode = firstNode;
        }

        public T next() {
            T result;
            if (hasNext()) {
                result = nextNode.data;
                nextNode = nextNode.next; // Advance iterator
            } else
                throw new NoSuchElementException("Illegal call to next(); " + "iterator is after end of list.");
            return result; // Return next entry in iteration
        } // end next

        @Override
        public boolean hasNext() {
            return nextNode != null;
        }
    }

}
