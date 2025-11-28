//
//      Name:       Perez, Jacob
//      Project:    3
//      Due:        12/03
//      Course: cs-2400-01-f24
//      Description: An array based implementation of a hashed Dictionary

import java.util.Iterator;
import java.util.NoSuchElementException;

public class HashedDictionary<K, V> implements DictionaryInterface<K, V> {

    private static final int DEFAULT_CAPACITY = 5;
    private static final int MAX_CAPACITY = 10000;
    private static final int MAX_SIZE = 2 * MAX_CAPACITY;
    private static final double MAX_LOAD_FACTOR = 0.5;
    protected final Entry<K, V> AVAILABLE = new Entry<>(null, null);
    int numCollisions;
    private int numberOfEntries;
    private Entry<K, V>[] hashTable;
    private int tableSize; // Must be prime
    private boolean integrityOK = false;

    public HashedDictionary() {
        this(DEFAULT_CAPACITY);
    }

    public HashedDictionary(int capacity) {
        checkCapacity(capacity);
        numberOfEntries = 0;
        numCollisions = 0;

        int tableSize = getNextPrime(capacity);
        checkSize(tableSize);

        @SuppressWarnings("unchecked")
        Entry<K, V>[] temp = (Entry<K, V>[]) new Entry[tableSize];
        hashTable = temp;
        integrityOK = true;
    }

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
                index = linearProbe(index, key);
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

    @Override
    public V getValue(K key) {
        checkInegrity();
        V result = null;
        int index = getHashIndex(key);//calculates initial hash index
        int foundIndex = linearProbe(index, key);//probes for index if there was collisions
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

    @Override
    public boolean isEmpty() {
        return numberOfEntries == 0;
    }

    @Override
    public int getSize() {
        return numberOfEntries;

    }

    @Override
    public boolean contains(K key) {
        return getHashIndex(key) != -1;
    }

    @Override
    public Iterator getKeyIterator() {
        return new KeyIterator();
    }

    @Override
    public Iterator getValueIterator() {
        return new ValueIterator();
    }

    @Override
    public V remove(K key) throws Exception {

        if(numberOfEntries <= 0){
            throw new Exception("Dictionary is empty");
        }

        V removedValue = null;
        int index = getHashIndex(key);

        if (key == hashTable[index].getKey() && hashTable[index] != null) {
            hashTable[index] = null;
            numberOfEntries--;
        }
        return removedValue;
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Not implemented");

    }

    private void checkSize(int value) {
        if (value > MAX_SIZE) {
            throw new IllegalArgumentException();
        }
    }

    private int getNextPrime(int size) {
        while (!isPrime(size)) {
            size++;
        }
        return size;
    }

    private boolean isPrime(int number) {
        if (number < 2) return false;
        for (int i = 2; i <= Math.sqrt(number); i++) {
            if (number % i == 0) {
                return false;
            }
        }
        return true;
    }

    private int linearProbe(int index, K key) {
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

    private void checkCapacity(int capacity) {
        int newSize = getNextPrime(capacity);
        checkSize(newSize);
    }

    private int getHashIndex(Object key) {
        int hashIndex = key.hashCode() % hashTable.length;
        if (hashIndex < 0) {
            hashIndex = hashIndex + hashTable.length;
        }
        return hashIndex;
    }

    private boolean isHashTableTooFull() {
        return ((double) numberOfEntries / hashTable.length) >= MAX_LOAD_FACTOR;
    }

    private void enlargeHashTable() {
        Entry<K, V>[] oldTable = hashTable;
        int oldTableSize = oldTable.length;
        int newSize = getNextPrime(oldTableSize * 2);
        checkSize(newSize);

        @SuppressWarnings("unchecked")
        Entry<K, V>[] temp = (Entry<K, V>[]) new Entry[newSize];
        hashTable = temp;
        numCollisions = 0;

        for (int i = 0; i < oldTableSize; i++) {
            if (oldTable[i] != null) {
                add(oldTable[i].getKey(), oldTable[i].getValue());
            }
        }
    }

    private class KeyIterator implements Iterator<K> {
        private int currentIndex;
        private int numberLeft;

        private KeyIterator() {
            currentIndex = 0;
            numberLeft = numberOfEntries;
        }

        public boolean hasNext() {
            return numberLeft > 0;
        }

        public K next() {
            K result = null;
            if (hasNext()) {
                while ((hashTable[currentIndex] == null) || hashTable[currentIndex].getKey() == AVAILABLE) {
                    currentIndex++;
                }
                result = hashTable[currentIndex].getKey();
                numberLeft--;
                currentIndex++;
            } else
                throw new NoSuchElementException();
            return result;
        }
    }

    private class ValueIterator implements Iterator<V> {
        private int currentIndex;
        private int numberLeft;

        private ValueIterator() {
            currentIndex = 0;
            numberLeft = numberOfEntries;
        }

        public boolean hasNext() {
            return numberLeft > 0;
        }

        public V next() {
            V result = null;
            if (hasNext()) {
                while ((hashTable[currentIndex] == null) || hashTable[currentIndex].getKey() == AVAILABLE) {
                    currentIndex++;
                }
                result = hashTable[currentIndex].getValue();
                numberLeft--;
                currentIndex++;

            } else {
                throw new NoSuchElementException();
            }
            return result;
        }
    }

    private class Entry<K, V> {
        private final K key;
        private V value;

        private Entry(K searchKey, V dataValue) {
            key = searchKey;
            value = dataValue;
        }

        private K getKey() {
            return key;
        }

        private V getValue() {
            return value;
        }

        private void setValue(V newValue) {
            value = newValue;
        }
    }
}

