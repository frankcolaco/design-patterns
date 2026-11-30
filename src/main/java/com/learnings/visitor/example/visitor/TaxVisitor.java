package com.learnings.visitor.example.visitor;

import com.learnings.visitor.example.concrete.Liquor;
import com.learnings.visitor.example.concrete.Necessity;
import com.learnings.visitor.example.concrete.Tobacco;

import java.text.DecimalFormat;

public class TaxVisitor implements Visitable{

    DecimalFormat df = new DecimalFormat("#.##");

    @Override
    public double calculateTax(Necessity necessity) {
        System.out.println("Price of Necessity: ");
        return Double.parseDouble(df.format((necessity.getPrice()*0.0)+necessity.getPrice()));
    }

    @Override
    public double calculateTax(Liquor liqour) {
        System.out.println("Price of Liquor: ");
        return Double.parseDouble(df.format((liqour.getPrice()*0.35)+liqour.getPrice()));
    }

    @Override
    public double calculateTax(Tobacco tobaco) {
        System.out.println("Price of Tobacco: ");
        return Double.parseDouble(df.format((tobaco.getPrice()*0.45)+tobaco.getPrice()));
    }
}
