package interfaces;

@FunctionalInterface
public interface ReducerOp<T> {
    T reduce(T left, T right);
}