package com.patterns.structural;

interface Shape {
    void draw();
}

class Circle implements Shape {
    public void draw() { System.out.println("Drawing Circle"); }
}

class ShapeDecorator implements Shape {
    protected Shape decoratedShape;
    public ShapeDecorator(Shape shape) { this.decoratedShape = shape; }
    public void draw() { decoratedShape.draw(); }
}

class RedBorderDecorator extends ShapeDecorator {
    public RedBorderDecorator(Shape shape) { super(shape); }
    public void draw() {
        decoratedShape.draw();
        System.out.println("Adding red border");
    }
}

public class DecoratorExample {
    public static void main(String[] args) {
        Shape circle = new Circle();
        Shape redCircle = new RedBorderDecorator(circle);
        circle.draw();
        redCircle.draw();
    }
}
