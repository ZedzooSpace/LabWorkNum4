package classes;

import java.util.Objects;

public final class Storage<T> {
    private final T value;

    public Storage() {
        this.value = null;
    }

    public Storage(T value) {
        this.value = value;
    }

    public T getValue() {
        return value;
    }

    public T getOrDefault(T alternative) {
        return value != null ? value : alternative;
    }

    public boolean isNull() {
        return value == null;
    }

    @Override
    public String toString() {
        return "classes.Storage{" +
                "value=" + value +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Storage<?> storage)) return false;
        return Objects.equals(value, storage.value);
    }

    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
}