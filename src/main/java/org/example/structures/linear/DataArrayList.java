package org.example.structures.linear;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class DataArrayList<Item> implements IList<Item> {
    private static final int INITIAL_SIZE = 10;
    private static final float GROWTH_FACTOR = 1.5f;

    private int count = 0;
    private int capacity = INITIAL_SIZE;
    private Item[] items = generateArray(INITIAL_SIZE);

    @SuppressWarnings("unchecked")
    private Item[] generateArray(int size) {
        return (Item[]) new Object[size];
    }

    private void emptyCheck() {
        if (getCount() < 1)
            throw new NoSuchElementException("List is empty");
    }

    private void rangeCheck(int index, int max) {
        if (index < 0 || index > max)
            throw new IndexOutOfBoundsException("Index " + index + "is out of bounds.");
    }

    private void ensureCapacity() {
        if (count < capacity) return;
        int newCapacity = (int) (capacity * GROWTH_FACTOR);
        Item[] newElements = generateArray(newCapacity);
        System.arraycopy(items, 0, newElements, 0, capacity);
        capacity = newCapacity;
        items = newElements;
    }

    @Override
    public int getCount() {
        return count;
    }

    @Override
    public Item get(int index) throws IndexOutOfBoundsException, NoSuchElementException {
        emptyCheck();
        rangeCheck(index, getCount() - 1);
        return items[index];
    }

    @Override
    public void set(int index, Item item) throws IndexOutOfBoundsException {
        rangeCheck(index, getCount() - 1);
        items[index] = item;
    }

    @Override
    public int indexOf(Item item) {
        for (int i = 0; i < getCount(); i++) {
            Item value = items[i];
            if (value.equals(item))
                return i;
        }
        return -1;
    }

    @Override
    public void insert(int index, Item item) {
        rangeCheck(index, getCount());
        ensureCapacity();
        for (int i = getCount(); i > index; i--) {
            items[i] = items[i - 1];
        }
        items[index] = item;
        count++;
    }

    @Override
    public Item removeByIndex(int index) throws IndexOutOfBoundsException, NoSuchElementException {
        emptyCheck();
        rangeCheck(index, getCount() - 1);
        Item removed = items[index];
        for (int i = index; i < getCount(); i++) {
            items[i] = items[i + 1];
        }
        items[getCount() - 1] = null;
        count--;
        return removed;
    }

    @Override
    public int removeByValue(Item item) {
        int index = indexOf(item);
        if (index != -1) removeByIndex(index);
        return index;
    }

    @Override
    public Iterator<Item> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < getCount();
            }

            @Override
            public Item next() {
                return items[index++];
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(count).append(" [");
        for (int i = 0; i < count; i++) {
            sb.append(items[i]);
            if (i < count - 1) sb.append(", ");
        }
        sb.append("]\n");
        return sb.toString();
    }
}
