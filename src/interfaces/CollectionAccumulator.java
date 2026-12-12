package interfaces;

@FunctionalInterface
public interface CollectionAccumulator<P, T> {
    void accept(P collection, T element);
}