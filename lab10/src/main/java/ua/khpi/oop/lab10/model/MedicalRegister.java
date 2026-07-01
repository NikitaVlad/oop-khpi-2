package ua.khpi.oop.lab10.model;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class MedicalRegister<T> implements Iterable<T> {
    private final int BASE_FACTOR = 2;
    private final int BASE = 8;
    private T[] items;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public MedicalRegister() {
        capacity = BASE;
        items = (T[]) new Object[capacity];
    }

    @SuppressWarnings("unchecked")
    public MedicalRegister(int capacity) {
        if(capacity<0)
            throw new IllegalArgumentException("Capacity cant be negative");
        this.capacity = capacity;
        items = (T[]) new Object[this.capacity];
    }

    public int size() {return size;}
    public boolean isEmpty() {return size == 0;}
    public int capacity() {return capacity;}

    public void add(T item) {
        if(size == capacity) resize();
        items[size++] = item;
    }

    public T remove(int index) {
        if(index<0 || index>=size)
            throw new IndexOutOfBoundsException("Index out of bounds");
        T removed = items[index];
        for(int i=index;i<size-1;i++)
            items[i] = items[i+1];
        items[--size] = null;
        return removed;
    }

    public T get(int index) {
        if(index<0 || index>=size)
            throw new IndexOutOfBoundsException("Index out of bounds");
        return items[index];
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        capacity*=BASE_FACTOR;
        T[] newItems = (T[]) new Object[capacity];
        System.arraycopy(items, 0, newItems, 0, size);
        items=newItems;
    }

    @Override
    public Iterator<T> iterator() {
        return new MedicalRegisterIterator();
    }

    private class MedicalRegisterIterator implements Iterator<T> {
        private int currentIndex = 0;

        @Override
        public boolean hasNext() { return currentIndex < size; }

        @Override
        public T next() {
            if(!hasNext())
                throw new NoSuchElementException("No more elements in the medical register");
            return items[currentIndex++];
        }
    }
}
