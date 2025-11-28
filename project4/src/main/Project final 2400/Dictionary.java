/*
   Name: Kakumani, Sahith
   Project: Final
   Due: 12/2/24
   Course: CS 2400-01-f24
   
   Description: 
	This is a hashed dicitonary implementation of DictionaryInterface that uses linear probing and has add, getValue and getKeyIterator methods.
*/

import java.util.Iterator;
import java.util.NoSuchElementException;


public class Dictionary<K, V> implements DictionaryInterface<K, V> {
    // The dictionary
    private int numberOfEntries;
    private static final int DEFAULT_CAPACITY = 31; // Must be prime

    // The hash table
    private Entry<K, V>[] hashTable;
    private int tableSize; // Must be prime
    private boolean integrityOK = false;
    private int numOfCollisions;
    private static final int MAX_CAPACITY = 10000;
    private static final int MAX_SIZE = 2 * MAX_CAPACITY;
    private static final double MAX_LOAD_FACTOR = 0.5;

    // Placeholder for removed entries
    protected final Entry<K, V> AVAILABLE = new Entry<>(null, null);

    public Dictionary() {
        numberOfEntries = 0;

        // Set up hash table size as next prime number if initialCapacity isn’t prime
        tableSize = getNextPrime(DEFAULT_CAPACITY);
        // Safe cast as the array will contain null entries
        @SuppressWarnings("unchecked")
        Entry<K, V>[] temp = (Entry<K, V>[]) new Entry[tableSize];
        hashTable = temp;
        integrityOK = true;// Call next constructor
    }

    public Dictionary(int initialCapacity) {
        numberOfEntries = 0;

        // Set up hash table size as next prime number if initialCapacity isn’t prime
        tableSize = getNextPrime(initialCapacity);

        // Safe cast as the array will contain null entries
        @SuppressWarnings("unchecked")
        Entry<K, V>[] temp = (Entry<K, V>[]) new Entry[tableSize];
        hashTable = temp;
        integrityOK = true;
    }


    private class Entry<K, V> {
        private K key;
        private V value;

        private Entry(K nKey, V nValue) {
            key = nKey;
            value = nValue;
        }

        public K getKey() {
            return key;
        }

        public V getValue() {
            return value;
        }

        public void setValue(V nValue) {
            value = nValue;
        }
    }

    private int getHashIndex(K key) {
        int hashIndex = getHashCode(key) % hashTable.length;
        if (hashIndex < 0) {
            hashIndex = hashIndex + hashTable.length;
        }
        return hashIndex;
    }

    private int getHashCode(K key) {
        String s = key.toString();
        int hash = 0;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            hash = 31 * hash + s.charAt(i);
        }
        return hash;
    }


    private int getNextPrime(int num) {
        while (!isPrime(num)) {
            num++;
        }
        return num;
    }

    private boolean isPrime(int num) {
        if (num < 2) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) return false;
        }
        return true;
    }

    private void checkIntegrity() {
        if (!integrityOK) {
            throw new SecurityException("HashedDictionary object is corrupt.");
        }
    }


    private class KeyIterator implements Iterator<K> {
        private int currentIndex; // Current position in hash table
        private int numberLeft; // Number of entries left in iteration

        private KeyIterator() {
            currentIndex = 0;
            numberLeft = numberOfEntries;
        } // end default constructor

        public boolean hasNext() {
            return numberLeft > 0;
        } // end hasNext

        public K next() {
            K result = null;
            if (hasNext()) {
                // Skip table locations that do not contain a current entry
                while ((hashTable[currentIndex] == null) || hashTable[currentIndex] == AVAILABLE) {
                    currentIndex++;
                } // end while
                result = hashTable[currentIndex].getKey();
                numberLeft--;
                currentIndex++;
            } else {
                throw new NoSuchElementException();
            }
            return result;
        }

    }

    /**
     * Adds a new entry to this dictionary. If the given search key
     * already exists in the dictionary, replaces the corresponding value.
     *
     * @param key   An object search key of the new entry.
     * @param value An object associated with the search key.
     * @return Either null if the new entry was added to the dictionary
     * or the value that was associated with key if that
     * value was replaced.
     */

    @Override
    public V add(K key, V value) {

        if (isHashTableTooFull()) {
            enlargeHashTable();
        }

        V result = null;

        if ((key == null) || (value == null)) {
            throw new NullPointerException();
        }
        int index = getHashIndex(key);

        if (key != hashTable[index]) {
            if (hashTable[index] == null) {
                hashTable[index] = new Entry<>(key, value);
                return result; //key is put in available index
            } else {
                index = probe(index, key);
                hashTable[index] = new Entry<>(key, value); //occurs when there is a collision
            }
            numberOfEntries++;
        } else {
            result = hashTable[index].getValue(); //duplicate word increments value counter
            hashTable[index].setValue(value);
            return result;
        }
        return result;
    }

    private int probe(int index, K key) {

        boolean found = false;
        int availableStateIndex = -1;
        while (!found && (hashTable[index] != null)) {
            if (hashTable[index] != AVAILABLE) {
                if (key.equals(hashTable[index].getKey())) {
                    found = true; //ends if key is found

                } else {
                    index = (index + 1) % hashTable.length; //increment by one
                }

            } else {  // Case when hashTable[index] == AVAILABLE
                if (availableStateIndex == -1) {
                    availableStateIndex = index;
                }
                index = (index + 1) % hashTable.length;
            }
        }

        if (found || (availableStateIndex == -1)) {
            return index; //if availableStateIndex didn't have to update
        } else {
            return availableStateIndex;
        }
    }

    private boolean isHashTableTooFull() {
        return ((double) numberOfEntries / hashTable.length) >= MAX_LOAD_FACTOR;
    }

    private void checkSize(int value) {
        if (value > MAX_SIZE) {
            throw new IllegalArgumentException();
        }
    }

    private void enlargeHashTable() {
        Entry<K, V>[] oldTable = hashTable;
        int oldTableSize = oldTable.length;
        int newSize = getNextPrime(oldTableSize * 2);
        checkSize(newSize);

        @SuppressWarnings("unchecked")
        Entry<K, V>[] temp = (Entry<K, V>[]) new Entry[newSize];
        hashTable = temp;
        numOfCollisions = 0;

        for (int i = 0; i < oldTableSize; i++) {
            if (oldTable[i] != null) {
                add(oldTable[i].getKey(), oldTable[i].getValue());
            }
        }
    }

    /**
     * Retrieves from this dictionary the value associated with a
     * given search key.
     *
     * @param key An object search key of the entry to be retrieved.
     * @return Either the value that is associated with the search key
     * or null if no such object exists.
     */
    /*
    public V getValue(K key) {
		checkIntegrity();
		V result = null;
		int index = getHashIndex(key);
		if ((hashTable[index] != null) && (hashTable[index] != AVAILABLE)) {
			result = hashTable[index].getValue(); // Key found; get value
		}
		// Else key not found; return null
		return result;
	}
    */
    @Override
    public V getValue(K key) {
        checkInegrity();
        V result = null;
        int index = getHashIndex(key);//calculates initial hash index
        int foundIndex = probe(index, key);//probes for index if there was collisions
        if ((hashTable[foundIndex] != null) && (hashTable[foundIndex] != AVAILABLE) && key.equals(hashTable[foundIndex].getKey())) {
            result = hashTable[foundIndex].getValue();
        }
        return result;
    }

    private void checkInegrity() {
        if (!integrityOK) {
            throw new RuntimeException("Dictionary is corrupt");
        }
    }

    /**
     * Creates an iterator that traverses all search keys in this dictionary.
     *
     * @return An iterator that provides sequential access to the search
     * keys in the dictionary.
     */
    @Override
    public Iterator<K> getKeyIterator() {
        return new KeyIterator();
    }

    public int getCollisionCount() {
        return numOfCollisions;
    }


    /**
     * Removes a specific entry from this dictionary.
     *
     * @param key An object search key of the entry to be removed.
     * @return Either the value that was associated with the search key
     * or null if no such object exists.
     */
    @Override
    public V remove(K key) {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    /**
     * Sees whether a specific entry is in this dictionary.
     *
     * @param key An object search key of the desired entry.
     * @return True if key is associated with an entry in the dictionary.
     */
    @Override
    public boolean contains(K key) {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    /**
     * Creates an iterator that traverses all values in this dictionary.
     *
     * @return An iterator that provides sequential access to the values
     * in this dictionary.
     */

    @Override
    public Iterator<V> getValueIterator() {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    /**
     * Sees whether this dictionary is empty.
     *
     * @return True if the dictionary is empty.
     */
    @Override
    public boolean isEmpty() {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    /**
     * Gets the size of this dictionary.
     *
     * @return The number of entries (key-value pairs) currently in the dictionary.
     */
    @Override
    public int getSize() {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

    /**
     * Removes all entries from this dictionary.
     */
    @Override
    public void clear() {
        throw new UnsupportedOperationException("This operation is not implemented");
    }

}