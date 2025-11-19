package io.github.coderodde.encoding;

import java.util.Objects;

public final class SymbolEntry<S extends Comparable<? super S>> 
     implements Comparable<SymbolEntry<S>> {

    public final S symbol;
    public final double weight;

    public SymbolEntry(final S symbol, final double weight) {
        this.symbol = Objects.requireNonNull(symbol);
        this.weight = validateWeight(weight);
    }

    private static double validateWeight(final double weight) {
        if (Double.isNaN(weight)) {
            throw new IllegalArgumentException(
                    "The input weight is NaN");
        }

        if (weight <= 0.0) {
            throw new IllegalArgumentException(
                    String.format("weight(%f) <= 0.0", weight));
        }

        if (Double.isInfinite(weight)) {
            throw new IllegalArgumentException("weight is +Infinity");
        }

        return weight;
    }

    @Override
    public String toString() {
        return String.format("[%s: %f]", symbol.toString(), weight);
    }

    @Override
    public int compareTo(final SymbolEntry<S> o) {
        final int cmp = Double.compare(o.weight,
                                         weight);

        if (cmp != 0) {
            return cmp;
        }

        return symbol.compareTo(o.symbol);
    }

    @Override
    public boolean equals(final Object object) {
        final SymbolEntry<S> other = (SymbolEntry<S>) object;
        return symbol.equals(other.symbol);
    }

    @Override
    public int hashCode() {
        return symbol.hashCode();
    }
}