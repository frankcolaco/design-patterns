package com.learnings.visitor.gitref.concrete;

import com.learnings.visitor.gitref.visitor.Visitable;

public interface Visitor {

    double accept(Visitable visitable);
}
