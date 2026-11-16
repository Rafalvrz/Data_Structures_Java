package com.dsa.List.Generics;

public class BoxGenericRptr<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}
