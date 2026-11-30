package com.learnings.visitor.example.visitor;

import com.learnings.visitor.example.concrete.Liquor;
import com.learnings.visitor.example.concrete.Necessity;
import com.learnings.visitor.example.concrete.Tobacco;

public interface Visitable {


    double calculateTax(Necessity necessity);
    double calculateTax(Liquor liqour);
    double calculateTax(Tobacco tobaco);

}
