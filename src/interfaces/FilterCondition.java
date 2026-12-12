package interfaces;

@FunctionalInterface
public interface FilterCondition<T> {
    boolean test(T value);
}