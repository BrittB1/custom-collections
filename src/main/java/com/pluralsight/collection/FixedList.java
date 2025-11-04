package com.pluralsight.collection;

import java.util.ArrayList;
import java.util.List;

public class FixedList <T> {

    List<T> items;
    int maxSize;

    public FixedList(int maxSize) {
        this.maxSize = maxSize;
        this.items = new ArrayList<>();
    }

    public void add(T item) {
        if (items.size() >= maxSize) {
            System.out.println("❌ Max capacity! Can't add an item");

        } else {
            items.add(item);
        }
    }
    public List<T> getItems() {
        return items;
    }
}
