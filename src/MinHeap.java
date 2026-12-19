import java.util.Arrays;
import java.util.NoSuchElementException;

@SuppressWarnings("unchecked")
public class MinHeap<T extends Comparable<T>> {

    private Object[] elements;
    private int size;

    public MinHeap() {
        elements = new Object[4];
        size = 0;
    }

    public void insert(T item) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size] = item;
        siftUp(size);
        size++;
    }

    public T removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        T minItem = (T) elements[0];
        size--;
        if (size > 0) {
            elements[0] = elements[size];
            elements[size] = null;
            siftDown(0);
        } else {
            elements[0] = null;
        }
        return minItem;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        return (T) elements[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void siftUp(int index) {
        int currentIndex = index;
        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            T currentItem = (T) elements[currentIndex];
            T parentItem = (T) elements[parentIndex];
            if (currentItem.compareTo(parentItem) < 0) {
                elements[currentIndex] = parentItem;
                elements[parentIndex] = currentItem;
                currentIndex = parentIndex;
            } else {
                break;
            }
        }
    }

    private void siftDown(int index) {
        int currentIndex = index;
        while (true) {
            int leftIndex = 2 * currentIndex + 1;
            int rightIndex = 2 * currentIndex + 2;
            int smallestIndex = currentIndex;

            if (leftIndex < size && ((T) elements[leftIndex]).compareTo((T) elements[smallestIndex]) < 0) {
                smallestIndex = leftIndex;
            }
            if (rightIndex < size && ((T) elements[rightIndex]).compareTo((T) elements[smallestIndex]) < 0) {
                smallestIndex = rightIndex;
            }
            if (smallestIndex != currentIndex) {
                Object temp = elements[currentIndex];
                elements[currentIndex] = elements[smallestIndex];
                elements[smallestIndex] = temp;
                currentIndex = smallestIndex;
            } else {
                break;
            }
        }
    }
}
