package com.learnings.factory_method.educative;

/**
 * The above is an example of a Simple Factory and isn't really a pattern but a common programming idiom.
 * You could also mark the make method static to skip the factory_method object creation step.
 * However, since static methods can't be overridden in subclasses because they are unique to a class,
 * we won't be able to subclass the Static Factory.
 * Remember simple and static factories aren't the same as the factory_method method pattern.
 *
 */
public class SimpleF16Factory {

    public static F16 makeF16(String variant) {

        return switch (variant) {
            case "A" -> new F16A();
            case "B" -> new F16B();
            default -> new F16();
        };
    }
}
