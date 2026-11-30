package com.learnings.visitor.gitref.visitor;

import com.learnings.visitor.gitref.concrete.Liquor;
import com.learnings.visitor.gitref.concrete.Necessity;
import com.learnings.visitor.gitref.concrete.Tobacco;

public interface Visitable {


    double calculateTax(Necessity necessity);
    double calculateTax(Liquor liqour);
    double calculateTax(Tobacco tobaco);

}
