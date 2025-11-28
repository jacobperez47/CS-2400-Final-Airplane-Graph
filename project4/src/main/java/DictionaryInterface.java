import java.util.Iterator;

//
//      Name:       Perez, Jacob
//      Project:    4
//      Due:        12/06
//      Course: cs-2400-01-f24
//      Description: Interface for dictionary adt

/**
 * An interface for a dictionary with distinct search keys.
 * Search keys and associated values are not null
 */
public interface DictionaryInterface<K, V> {

    /**
     * Adds a new entry to this dictionary. If the given search key already
     * exists in the dictionary, replaces the corresponding value.
     *
     * @param key   An object search key of the new entry.
     * @param value An object associated with the search key.
     * @return Either null if the new entry was added to the dictionary
     * or the value that was associated with key if that value
     * was replaced.
     */
    V add(K key, V value);

    /**
     * Removes a specific entry from this dictionary.
     *
     * @param key An object search key of the entry to be removed.
     * @return Either the value that was associated with the search key
     * or null if no such object exists.
     */
    V remove(K key) throws Exception;

    /**
     * Retrieves from this dictionary the value associated with a given
     * search key.
     *
     * @param key An object search key of the entry to be retrieved.
     * @return Either the value that is associated with the search key
     * or null if no such object exists.
     * Throws Exception if dictionary is empty
     */
    V getValue(K key);

    /**
     * Sees whether a specific entry is in this dictionary.
     *
     * @param key An object search key of the desired entry.
     * @return True if key is associated with an entry in the dictionary.
     */
    boolean contains(K key);

    /**
     * Creates an iterator that traverses all search keys in this dictionary.
     *
     * @return An iterator that provides sequential access to the search
     * keys in the dictionary.
     */
    Iterator<K> getKeyIterator();

    /**
     * Creates an iterator that traverses all values in this dictionary.
     *
     * @return An iterator that provides sequential access to the values
     * in this dictionary.
     */
    Iterator<V> getValueIterator();

    /**
     * Sees whether this dictionary is empty.
     *
     * @return True if the dictionary is empty.
     */
    boolean isEmpty();

    /**
     * Gets the size of this dictionary.
     *
     * @return The number of entries (key-value pairs) currently
     * in the dictionary.
     */
    int getSize();

    /**
     * Removes all entries from this dictionary.
     */
    void clear();

}


