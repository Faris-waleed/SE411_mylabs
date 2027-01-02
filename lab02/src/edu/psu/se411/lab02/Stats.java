package edu.psu.se411.lab02;

import java.util.Iterator;
import java.util.List;

public class Stats {

    public static <T extends Comparable<T>> T max(List<T> items) {
        Iterator<T> iterator = items.iterator();
        // next() throws NoSuchElementException if the list is empty.
        T largest = iterator.next();
        while (iterator.hasNext()) {
            T item = iterator.next();
            if (item.compareTo(largest) > 0) {
                largest = item;
            }
        }
        return largest;
    }

    public static <T> void copy(List<? extends T> source, List<? super T> target) {
        target.addAll(source);
    }

    public static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
