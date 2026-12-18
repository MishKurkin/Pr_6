package collections;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Задание 3. Собственная коллекция, аналогичная ArrayList.
 * Хранит элементы во внутреннем массиве, который увеличивается при нехватке места.
 */
public class MyArrayList<E> implements Iterable<E> {

    private static final int DEFAULT_CAPACITY = 10;

    private Object[] data;
    private int size;

    /** Создаёт пустой список с ёмкостью по умолчанию (10). */
    public MyArrayList() {
        data = new Object[DEFAULT_CAPACITY];
    }

    /** Создаёт пустой список с заданной начальной ёмкостью. */
    public MyArrayList(int capacity) {
        if (capacity < 0) {
            throw new IllegalArgumentException("Отрицательная ёмкость: " + capacity);
        }
        data = new Object[capacity];
    }

    /** Создаёт список из элементов другой коллекции. */
    public MyArrayList(Collection<? extends E> col) {
        data = col.toArray();
        size = data.length;
    }

    // ---------- вспомогательные методы ----------

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", размер: " + size);
        }
    }

    private void checkIndexForAdd(int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Индекс: " + index + ", размер: " + size);
        }
    }

    /** Гарантирует, что внутренний массив вмещает не менее minCapacity элементов. */
    public void ensureCapacity(int minCapacity) {
        if (minCapacity > data.length) {
            int newCapacity = Math.max(minCapacity, data.length + (data.length >> 1) + 1);
            data = Arrays.copyOf(data, newCapacity);
        }
    }

    // ---------- добавление ----------

    public boolean add(E obj) {
        ensureCapacity(size + 1);
        data[size++] = obj;
        return true;
    }

    public void add(int index, E obj) {
        checkIndexForAdd(index);
        ensureCapacity(size + 1);
        System.arraycopy(data, index, data, index + 1, size - index);
        data[index] = obj;
        size++;
    }

    public boolean addAll(Collection<? extends E> col) {
        return addAll(size, col);
    }

    public boolean addAll(int index, Collection<? extends E> col) {
        checkIndexForAdd(index);
        Object[] arr = col.toArray();
        if (arr.length == 0) {
            return false;
        }
        ensureCapacity(size + arr.length);
        System.arraycopy(data, index, data, index + arr.length, size - index);
        System.arraycopy(arr, 0, data, index, arr.length);
        size += arr.length;
        return true;
    }

    // ---------- доступ ----------

    @SuppressWarnings("unchecked")
    public E get(int index) {
        checkIndex(index);
        return (E) data[index];
    }

    @SuppressWarnings("unchecked")
    public E set(int index, E obj) {
        checkIndex(index);
        E old = (E) data[index];
        data[index] = obj;
        return old;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    // ---------- поиск ----------

    public int indexOf(Object obj) {
        for (int i = 0; i < size; i++) {
            if (obj == null ? data[i] == null : obj.equals(data[i])) {
                return i;
            }
        }
        return -1;
    }

    public int lastIndexOf(Object obj) {
        for (int i = size - 1; i >= 0; i--) {
            if (obj == null ? data[i] == null : obj.equals(data[i])) {
                return i;
            }
        }
        return -1;
    }

    public boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    // ---------- удаление ----------

    @SuppressWarnings("unchecked")
    public E remove(int index) {
        checkIndex(index);
        E old = (E) data[index];
        int moved = size - index - 1;
        if (moved > 0) {
            System.arraycopy(data, index + 1, data, index, moved);
        }
        data[--size] = null;
        return old;
    }

    public boolean remove(Object obj) {
        int index = indexOf(obj);
        if (index < 0) {
            return false;
        }
        remove(index);
        return true;
    }

    public void clear() {
        for (int i = 0; i < size; i++) {
            data[i] = null;
        }
        size = 0;
    }

    // ---------- прочее ----------

    @SuppressWarnings("unchecked")
    public void sort(Comparator<? super E> comp) {
        Arrays.sort((E[]) data, 0, size, comp);
    }

    public MyArrayList<E> subList(int start, int end) {
        if (start < 0 || end > size || start > end) {
            throw new IndexOutOfBoundsException("start: " + start + ", end: " + end + ", размер: " + size);
        }
        MyArrayList<E> result = new MyArrayList<>(end - start);
        for (int i = start; i < end; i++) {
            result.add(get(i));
        }
        return result;
    }

    public Object[] toArray() {
        return Arrays.copyOf(data, size);
    }

    /** Текущая ёмкость внутреннего массива (для демонстрации). */
    public int capacity() {
        return data.length;
    }

    @Override
    public Iterator<E> iterator() {
        return new Iterator<E>() {
            private int cursor = 0;

            @Override
            public boolean hasNext() {
                return cursor < size;
            }

            @Override
            public E next() {
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                return get(cursor++);
            }
        };
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(data[i]);
        }
        return sb.append(']').toString();
    }
}
