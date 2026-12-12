package interfaces;

@FunctionalInterface
public interface FunctionMapper<T, P> {
    P apply(T value);
}