package classes;

import interfaces.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class CollectionProcessor {
    private String label;
    private int operationsCount;

    public CollectionProcessor() {
        this.label = "Обработчик коллекций";
        this.operationsCount = 0;
    }

    public CollectionProcessor(String label, int operationsCount) {
        this.label = label;
        this.operationsCount = operationsCount;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getOperationsCount() {
        return operationsCount;
    }

    public void setOperationsCount(int operationsCount) {
        this.operationsCount = operationsCount;
    }

    public <T, P> List<P> map(List<T> source, FunctionMapper<T, P> mapper) {
        if (source == null || mapper == null) {
            throw new IllegalArgumentException("Список и функция не должны быть null.");
        }
        List<P> result = new ArrayList<>();
        for (T item : source) {
            result.add(mapper.apply(item));
        }
        operationsCount++;
        return result;
    }

    public <T> List<T> filter(List<T> source, FilterCondition<T> condition) {
        if (source == null || condition == null) {
            throw new IllegalArgumentException("Список и условие не должны быть null.");
        }
        List<T> result = new ArrayList<>();
        for (T item : source) {
            if (condition.test(item)) {
                result.add(item);
            }
        }
        operationsCount++;
        return result;
    }

    public <T> T reduce(List<T> source, ReducerOp<T> reducer, T emptyDefault) {
        if (reducer == null) {
            throw new IllegalArgumentException("Операция сокращения не должна быть null.");
        }
        if (source == null || source.isEmpty()) {
            operationsCount++;
            return emptyDefault;
        }

        T accumulator = source.get(0);
        for (int i = 1; i < source.size(); i++) {
            accumulator = reducer.reduce(accumulator, source.get(i));
        }
        operationsCount++;
        return accumulator != null ? accumulator : emptyDefault;
    }

    public <T, P> P collect(List<T> source, CollectionFactory<P> factory, CollectionAccumulator<P, T> accumulator) {
        if (source == null || factory == null || accumulator == null) {
            throw new IllegalArgumentException("Список, фабрика и накопитель не должны быть null.");
        }
        P result = factory.create();
        for (T item : source) {
            accumulator.accept(result, item);
        }
        operationsCount++;
        return result;
    }

    @Override
    public String toString() {
        return "classes.CollectionProcessor{" +
                "label='" + label + '\'' +
                ", operationsCount=" + operationsCount +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CollectionProcessor that)) return false;
        return operationsCount == that.operationsCount && Objects.equals(label, that.label);
    }

    @Override
    public int hashCode() {
        return Objects.hash(label, operationsCount);
    }
}