package org.example.structures.linear;

import java.util.NoSuchElementException;

public interface IList<Item> extends Iterable<Item> {
    /**
     * Gets the number of items in the list.
     * @return the number of items in the list.
     */
    int getCount();

    /**
     * Gets an item by index. Throws if the index is invalid.
     * @param index the position of the item in the list.
     * @return the item at the specified index.
     * @throws IndexOutOfBoundsException if the index is invalid.
     * @throws NoSuchElementException if the list is empty.
     */
    Item get(int index) throws IndexOutOfBoundsException, NoSuchElementException;

    /**
     * Sets the value of the item at the given index.
     * @param index the position to set at.
     * @param item the value to set.
     * @throws IndexOutOfBoundsException if the index is invalid.
     */
    void set(int index, Item item) throws IndexOutOfBoundsException;

    /**
     * Finds the index of an item.
     * @param item the value to be searched.
     * @return the index of the item, if it exists, else -1.
     */
    int indexOf(Item item);

    /**
     * Inserts an item at the given position on the list.
     * @param index the index to insert at.
     * @param item the value to be inserted.
     */
    void insert(int index, Item item);

    /**
     * Removes an item from the list at the specified index.
     * @param index the position of the item to be removed.
     * @return the item removed.
     * @throws IndexOutOfBoundsException if the index is invalid.
     * @throws NoSuchElementException if the list is empty.
     */
    Item removeByIndex(int index) throws IndexOutOfBoundsException, NoSuchElementException;

    /**
     * Removes an item from the list if it exists.
     * @param item the value to be removed.
     * @return the index of the item removed, else -1.
     */
    int removeByValue(Item item);

    // Convenience Methods

    /**
     * Adds an item at the end of the list.
     * @param item the value to be added.
     */
    default void add(Item item) {
        insert(getCount(), item);
    }

    /**
     * Checks if the list contains an item or not.
     * @param item the element to check.
     * @return true if found, else false.
     */
    default boolean contains(Item item) {
        return indexOf(item) != -1;
    }
}
