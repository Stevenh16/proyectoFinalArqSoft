/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/**
 *
 * @author Steven
 * @param <E>
 */
public class SortedList<E> implements List<E> {
    private int size = 0;
    private E[] elements;
    private Comparator<E> comparator;

    @SuppressWarnings("unchecked")
    public SortedList(Comparator<E> comparator, int initialCapacity) {
        this.comparator = comparator;
        this.elements = (E[]) new Object[Math.max(initialCapacity, 10)];
    }

    public void setComparator(Comparator<E> comparator) {
        this.comparator = comparator;
        sort();
    }

    public E first() {
        return size > 0 ? elements[0] : null;
    }

    public E last() {
        return size > 0 ? elements[size - 1] : null;
    }

    private void growElementsSize() {
        elements = Arrays.copyOf(elements, elements.length * 2);
    }

    public E binarySearch(E key) {
        int index = Arrays.binarySearch(elements, 0, size, key, comparator);
        return (index >= 0) ? elements[index] : null;
    }

    public void sort(){
        Arrays.sort(elements, 0, size, comparator);
    }

    @Override
    public String toString() {
        return "SortedList{"+
                ", size=" + size +
                ", elements=" + Arrays.toString(elements)      +
                '}';
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public boolean contains(Object o) {
        for (int i = 0; i < size; i++) {
            if (Objects.equals(elements[i], o)) return true;
        }
        return false;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private int index = 0;

            @Override
            public boolean hasNext() {
                return index < size;
            }

            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return elements[index++];
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override
    public Object[] toArray() {
        return Arrays.copyOf(elements, size);
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> T[] toArray(T[] a) {
        if(a!=null) {
            if (a.length < size) {
                return (T[]) Arrays.copyOf(elements, size, a.getClass());
            }
            System.arraycopy(elements, 0, a, 0, size);
            if (a.length > size) {
                a[size] = null;
            }
            return a;
        } else {
            throw new NullPointerException();
        }
    }

    @Override
    public boolean add(E e) {
        if (size == elements.length)
            growElementsSize();

        int pos = Arrays.binarySearch(elements, 0, size, e, comparator);
        if (pos < 0) pos = -(pos + 1);

        System.arraycopy(elements, pos, elements, pos + 1, size - pos);
        elements[pos] = e;
        size++;
        return true;
    }

    @Override
    public boolean remove(Object o) {
        int index = indexOf(o);
        if (index < 0) return false;
        System.arraycopy(elements, index + 1, elements, index, size - index - 1);
        elements[--size] = null;
        return true;
    }

    @Override
    public boolean containsAll(Collection<?> c) {
        if(c==null) return false;
        for (Object o : c) {
            if(!contains(o)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public boolean addAll(Collection<? extends E> c) {
        if(c== null) return false;
        for(E e : c) {
            add(e);
        }
        return true;
    }

    @Override
    public boolean addAll(int index, Collection<? extends E> c) {
        return false;
    }

    @Override
    public boolean removeAll(Collection<?> c) {
        if(c == null) return false;
        boolean modified = false;
        for (Object o : c) {
            if (remove(o)) modified = true;
        }
        return modified;
    }

    @Override
    public boolean retainAll(Collection<?> c) {
        if (c == null) return false;
        boolean modified = false;
        for (int i = 0; i < size; i++) {
            if (!c.contains(elements[i])) {
                remove(elements[i]);
                modified = true;
            }
        }
        return modified;
    }

    @Override
    public void clear() {
        size = 0;
        Arrays.fill(elements, null);
    }

    @Override
    public E get(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
        return elements[index];
    }

    @Override
    public E set(int index, E element) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException();

        E old = elements[index];
        remove(index);
        add(element);
        return old;
    }

    @Override
    public void add(int index, E element) {
        throw new UnsupportedOperationException("Cannot insert at specific index in a sorted list.");
    }

    @Override
    public E remove(int index) {
        if(index >= 0 && index < size) {
            E e = elements[index];
            remove(e);
            return e;
        }
        return null;
    }

    @Override
    public int indexOf(Object o) {
        for (int i = 0; i < size; i++) {
            if(o.equals(elements[i])) return i;
        }
        return -1;
    }

    @Override
    public int lastIndexOf(Object o) {
        for (int i = size - 1; i >= 0; i--) {
            if (o.equals(elements[i])) return i;
        }
        return -1;
    }

    @Override
    public ListIterator<E> listIterator() {
        return listIterator(0);
    }

    @Override
    public ListIterator<E> listIterator(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }

        return new ListIterator<>() {
            private int cursor = index;
            private int lastRet = -1;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public E next() {
                if (!hasNext()) throw new NoSuchElementException();
                lastRet = cursor++;
                return elements[lastRet];
            }

            @Override
            public boolean hasPrevious() {
                return cursor > 0;
            }

            @Override
            public E previous() {
                if (!hasPrevious()) throw new NoSuchElementException();
                lastRet = --cursor;
                return elements[lastRet];
            }

            @Override
            public int nextIndex() {
                return cursor;
            }

            @Override
            public int previousIndex() {
                return cursor - 1;
            }

            @Override
            public void remove() {
                throw new UnsupportedOperationException();
            }

            @Override
            public void set(E e) {
                if (lastRet < 0) throw new IllegalStateException();
                elements[lastRet] = e;
            }

            @Override
            public void add(E e) {
                throw new UnsupportedOperationException();
            }
        };
    }

    @Override
    public List<E> subList(int fromIndex, int toIndex) {
        if (fromIndex < 0 || toIndex > size || fromIndex > toIndex)
            throw new IndexOutOfBoundsException();
        return Arrays.asList(Arrays.copyOfRange(elements, fromIndex, toIndex));
    }

}