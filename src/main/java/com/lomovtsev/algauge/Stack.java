package com.lomovtsev.algauge;


import java.util.Arrays;
import java.util.EmptyStackException;

// Вы можете найти утечку памяти?
public class Stack {
    private Object[] elements;
    private int size = 0;
    private static final int DEFAULT_INITIAL_CAPACITY = 16;

    public Stack() {
        elements = new Object[DEFAULT_INITIAL_CAPACITY];
    }

    public void push(Object e) {
        ensureCapacity();
        elements[size++] = e;
    }

    public Object pop() {
        if (size == 0)
            throw new EmptyStackException();
        var result = elements[--size];
        elements[size] = null;
        return result;
    }

    /**
     * Убеждаемся, что в стеке есть место хотя бы для одного
     * элемента; если нет - удваиваем емкость массива.
     */
    private void ensureCapacity() {
        if (elements.length == size)
            elements = Arrays.copyOf(elements, 2 * size + 1);
    }
}
