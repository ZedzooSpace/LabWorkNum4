package classes;

import java.util.Objects;

public class Box<T> {
    private T item;

    public Box() {
        this.item = null;
    }

    public Box(T item) {
        this.item = item;
    }

    public T getItem() {
        return item;
    }

    public void setItem(T item) {
        this.item = item;
    }

    public boolean isFull() {
        return item != null;
    }

    public boolean isEmpty() {
        return item == null;
    }

    public void put(T value) {
        if (isFull()) {
            throw new IllegalStateException("Коробка уже заполнена! Сначала заберите текущий объект.");
        }
        this.item = value;
    }

    public T take() {
        T current = this.item;
        this.item = null;
        return current;
    }

    @Override
    public String toString() {
        return "classes.Box{" +
                "item=" + item +
                ", full=" + isFull() +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Box<?> box)) return false;
        return Objects.equals(item, box.item);
    }

    @Override
    public int hashCode() {
        return Objects.hash(item);
    }
}