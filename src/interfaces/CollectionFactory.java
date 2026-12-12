package interfaces;

@FunctionalInterface
public interface CollectionFactory<P> {
    P create();
}