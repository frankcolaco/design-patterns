package com.learnings.prototype.example;

import lombok.SneakyThrows;

public abstract class Prototype<T> implements Cloneable {

    @SneakyThrows
    public T copy(){
        return (T) super.clone();
    }
}
