package com.learnings.visitor.example.concrete;

import com.learnings.visitor.example.visitor.Visitable;

public interface Visitor {

    double accept(Visitable visitable);
}
